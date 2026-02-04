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
    private final OrderRepository orderRepository;

    public Taco getTaco(Integer tacoId) throws ServiceException {
        Taco taco = tacoRepository.findById(tacoId).get(); 
        return taco;
    }

    public Taco designTaco(TacoDTO dto) throws ServiceException {
        int[] ingredients = dto.getIngredients();
        Order order = orderRepository.findById(1).get();

        Taco taco = new Taco();
        taco.setName(dto.getName());
        taco.setOrder(order);
        for (int i = 0; i < ingredients.length; i++){
            // taco.getIngredients().add(ingredientRepository.findById(ingredients[i]).get());
            taco.addIngredient(ingredientRepository.findById(ingredients[i]).get());
        }
        
        return tacoRepository.save(taco);
        // return taco;
    }

    public Order designTaco2(TacoDTO dto) throws ServiceException {
        int[] ingredients = dto.getIngredients();
        Order order = orderRepository.findById(1).get();
        // Optional<Order> optionalOrder = orderRepository.findById(1);
        // if (optionalOrder.isPresent()) {
        //     Order order = optionalOrder.get();
        // }

        Taco taco = new Taco();
        taco.setName(dto.getName());
        for (int i = 0; i < ingredients.length; i++){
            // taco.getIngredients().add(ingredientRepository.findById(ingredients[i]).get());
            taco.addIngredient(ingredientRepository.findById(ingredients[i]).get());
        }

        // taco.setOrder(order);
        order.addTaco(taco);

        return orderRepository.save(order);
        // return order;
    }
}