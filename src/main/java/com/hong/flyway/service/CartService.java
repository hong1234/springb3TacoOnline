package com.hong.flyway.service;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import com.hong.flyway.repository.*;
import com.hong.flyway.domain.*;

@Transactional
@RequiredArgsConstructor
@Service
public class CartService {

    private final CartRepository cartRepository;
    private final IngredientRepository ingredientRepository;
    private final OrderRepository orderRepository;

    public Order cartCheckOut(OrderDTO dto) throws ServiceException {

        Cart cart = getCartByUUID(dto.getUuid());

        Order order = new Order();
        order.setUuid(dto.getUuid());
        order.setDeliveryName(dto.getDeliveryName());
        order.setDeliveryStreet(dto.getDeliveryStreet());
        order.setDeliveryCity(dto.getDeliveryCity());
        order.setCcNumber(dto.getCcNumber());
        order.setShipmentPrice(new BigDecimal("5.99")); 
        // order.setCustomer(cart.getCustomer());  

        Item temp;
        BigDecimal total = BigDecimal.ZERO;
        for (Taco taco : cart.getTacos()) {
            total = (BigDecimal.valueOf(taco.getQty()).multiply(taco.getUnitPrice())).add(total);

            temp = new Item();
            temp.setName(taco.getName());
            temp.setUnitPrice(taco.getUnitPrice());
            temp.setQty(taco.getQty());

            for (Ingredient ing : taco.getIngredients()) {
                temp.addIngredient(ingredientRepository.findById(ing.getId()).get());
            }

            temp.setOrder(order);
            order.getItems().add(temp);
        }

        order.setItemsPrice(total);

        total = (BigDecimal.valueOf(Double.valueOf("5.99"))).add(total);
        order.setTotalPrice(total);

        order = orderRepository.save(order);
        
        // cartRepository.delete(cart);
        cartRepository.deleteById(cart.getId());

        // return orderRecord(order);
        return order;
    }


    public Cart getCart(Integer cartId) throws ServiceException {
        Cart cart = cartRepository.findById(cartId).get(); 
        return cart;
    }

    public Cart getCartByUuid(String uuId) throws ServiceException {
        return getCartByUUID(uuId); 
    }

    public Cart addTaco(TacoDTO dto) throws ServiceException { 
        int[] ingredients = dto.getIngredients();
        
        Taco taco = new Taco();
        taco.setName(dto.getName());
        // taco.setUnitPrice(dto.getUnitPrice());
        taco.setUnitPrice(new BigDecimal("7.99"));
        taco.setQty(dto.getQty());
    
        for (int i = 0; i < ingredients.length; i++){
            taco.addIngredient(ingredientRepository.findById(ingredients[i]).get());
        }

        Cart cart = getCartByUUID(dto.getUuid());
        cart.addTaco(taco);
        return cartRepository.save(cart);
    }

    public Cart getCartByUUID(String uuId) {
        Cart cart = cartRepository.findByUuid(uuId).orElse(new Cart());
        if (cart.getId()==null) {
            cart.setUuid(uuId);
            cart = cartRepository.save(cart);
        }
        return cart;
    }

    // public Cart getCartByUUID(String uuId) {
    //     Optional<Cart> optionalCart = cartRepository.findById(1);
    //     if (optionalCart.isPresent()) {
    //         return optionalCart.get(); 
    //     } else {
    //         Cart cart = new Cart();
    //         cart.setUuid(uuId);
    //         return cartRepository.save(cart);
    //     }
    // }

}