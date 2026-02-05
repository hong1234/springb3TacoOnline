package com.hong.flyway.service;

// import java.util.UUID;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.hong.flyway.repository.*;
import com.hong.flyway.domain.*;

@Transactional
@RequiredArgsConstructor
@Service
public class TacoService {

    private final TacoRepository tacoRepository; 
    private final IngredientRepository ingredientRepository;
    private final CartRepository cartRepository;

    public Taco getTaco(Integer tacoId) throws ServiceException {
        Taco taco = tacoRepository.findById(tacoId).get(); 
        return taco;
    }

    public Cart getCartByUUID(String uuId) {
        Cart cart = cartRepository.findByUuid(uuId).orElse(new Cart());
        if (cart.getId()==null) {
            cart.setUuid(uuId);
            cart = cartRepository.save(cart);
        }
        return cart;
    }

    public Cart designTaco3(TacoDTO dto) throws ServiceException {
        int[] ingredients = dto.getIngredients();

        // Cart cart = cartRepository.findById(1).get(); 
        // Cart cart = cartRepository.findByUuid(dto.getUuid()).get();
        // Optional<Cart> optionalCart = cartRepository.findById(1);
        // if (optionalCart.isPresent()) {
        //     Cart cart = optionalCart.get(); 
        // }

        Cart cart = getCartByUUID(dto.getUuid());

        Taco taco = new Taco();
        taco.setName(dto.getName());
        taco.setQty(dto.getQty());
        // taco.setQty(1);
        for (int i = 0; i < ingredients.length; i++){
            // taco.getIngredients().add(ingredientRepository.findById(ingredients[i]).get());
            taco.addIngredient(ingredientRepository.findById(ingredients[i]).get());
        }

        // taco.setCart(cart);
        cart.addTaco(taco);

        return cartRepository.save(cart);
        // return cart;
    }

    // public Taco designTaco(TacoDTO dto) throws ServiceException {
    //     int[] ingredients = dto.getIngredients();
    //     Cart cart = cartRepository.findById(1).get();

    //     Taco taco = new Taco();
    //     taco.setName(dto.getName());
    //     taco.setCart(cart);
    //     for (int i = 0; i < ingredients.length; i++){
    //         // taco.getIngredients().add(ingredientRepository.findById(ingredients[i]).get());
    //         taco.addIngredient(ingredientRepository.findById(ingredients[i]).get());
    //     }
        
    //     return tacoRepository.save(taco);
    //     // return taco;
    // }
    
}