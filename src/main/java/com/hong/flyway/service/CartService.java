package com.hong.flyway.service;

import java.util.List;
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