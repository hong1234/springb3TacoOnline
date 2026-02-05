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
public class CartService {

    private final CartRepository cartRepository;

    public Cart getCart(Integer cartId) throws ServiceException {
        Cart cart = cartRepository.findById(cartId).get(); 
        return cart;
    }

    public Cart getCartByUuid(String uuId) throws ServiceException {
        return getCartByUUID(uuId); 
    }

    public Cart getCartByUUID(String uuId) {
        Cart cart = cartRepository.findByUuid(uuId).orElse(new Cart());
        if (cart.getId()==null) {
            cart.setUuid(uuId);
            cart = cartRepository.save(cart);
        }
        return cart;
    }
}