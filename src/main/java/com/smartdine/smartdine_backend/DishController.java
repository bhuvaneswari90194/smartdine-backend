
package com.smartdine.smartdine_backend;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dishes")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "http://localhost:5174",
    "https://smartdine-frontend-gvmy69u8z-bhuvaneswari90194s-projects.vercel.app",
    "https://smartdine-frontend-gamma.vercel.app",
    "https://smartdine-frontend-69c65sgsv-prudhviraj0593s-projects.vercel.app"
})
public class DishController {

    private final DishRepository dishRepository;

    public DishController(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    @GetMapping
    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }

    @GetMapping("/{id}")
    public Dish getDishById(@PathVariable Long id) {
        return dishRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Dish addDish(@RequestBody Dish dish) {
        return dishRepository.save(dish);
    }

   @PutMapping("/{id}")
public Dish updateDish(@PathVariable Long id, @RequestBody Dish dish) {

    Dish existingDish = dishRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Dish not found"));

    dish.setId(existingDish.getId());

    return dishRepository.save(dish);
}
    @DeleteMapping("/{id}")
    public void deleteDish(@PathVariable Long id) {
        dishRepository.deleteById(id);
    }
}
