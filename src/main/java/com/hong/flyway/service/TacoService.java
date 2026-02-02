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
        Order order = orderRepository.findById(1).get();
        // Taco taco = new Taco();
        // taco.setName(dto.getName());

        // Ingredient ing = new Ingredient();
        // ing.setMark("THIT");
        // ing.setName("Thit lon");
        // ing.setIngredientType(IngredientType.valueOf("PROTEIN"));
        // ing = ingredientRepository.save(ing);

        // taco.getIngredients().add(ing);
        // taco = tacoRepository.save(taco);
        // return taco;

        Taco taco = new Taco();
        taco.setName(dto.getName());
        taco.setOrder(order);

        int[] ingredients = dto.getIngredients();
        for (int i = 0; i < ingredients.length; i++){
            taco.getIngredients().add(ingredientRepository.findById(ingredients[i]).get());
        }
        
        taco = tacoRepository.save(taco);
        return taco;
    }
}