package com.furniture.management.controller;

import com.furniture.management.entity.FurnitureProduct;
import com.furniture.management.service.FurnitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/furniture")
public class FurnitureController {

    @Autowired
    private FurnitureService furnitureService;

    @GetMapping
    public List<FurnitureProduct> listFurniture() {
        return furnitureService.getAll();
    }

    @GetMapping("/{id}")
    public FurnitureProduct getFurniture(@PathVariable Long id) {
        return furnitureService.getById(id);
    }

    @PostMapping
    public String createFurniture(@RequestBody FurnitureProduct product) {
        furnitureService.create(product);
        return "success";
    }

    @PutMapping
    public String updateFurniture(@RequestBody FurnitureProduct product) {
        furnitureService.update(product);
        return "success";
    }

    @PutMapping("/{id}")
    public String updateFurnitureById(@PathVariable Long id, @RequestBody FurnitureProduct product) {
        product.setId(id);
        furnitureService.update(product);
        return "success";
    }

    @DeleteMapping("/{id}")
    public String deleteFurniture(@PathVariable Long id) {
        furnitureService.delete(id);
        return "success";
    }

    @GetMapping("/search")
    public List<FurnitureProduct> searchFurniture(@RequestParam String keyword) {
        return furnitureService.search(keyword);
    }
}
