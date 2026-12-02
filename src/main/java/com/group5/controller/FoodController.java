
package com.group5.controller;

import com.group5.entity.Food;
import com.group5.repository.FoodRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin
public class FoodController {

    private final FoodRepository foodRepository;

    public FoodController(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    // READ ALL
    @GetMapping
    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Food> getFoodById(@PathVariable Integer id) {
        return foodRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE
    @PostMapping
    public Food createFood(@RequestBody Food food) {
        food.setId(null);
        return foodRepository.save(food);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Food> updateFood(
            @PathVariable Integer id,
            @RequestBody Food request) {

        return foodRepository.findById(id).map(food -> {
            food.setCategoryId(request.getCategoryId());
            food.setFoodName(request.getFoodName());
            food.setDescription(request.getDescription());
            food.setPrice(request.getPrice());
            food.setImg(request.getImg());

            return ResponseEntity.ok(foodRepository.save(food));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFood(@PathVariable Integer id) {
        if (!foodRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        foodRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
