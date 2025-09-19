package com.mall.management.controller;

import com.mall.management.entity.Mall;
import com.mall.management.repository.MallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/malls")
public class MallController {

    @Autowired
    private MallRepository mallRepository;

    // GET all malls
    @GetMapping
    public List<Mall> getAllMalls() {
        return mallRepository.findAll();
    }

    // POST create new mall
    @PostMapping
    public Mall createMall(@RequestBody Mall mall) {
        return mallRepository.save(mall);
    }
 // DELETE a mall by ID
    @DeleteMapping("/{id}")
    public void deleteMall(@PathVariable Long id) {
        mallRepository.deleteById(id);
    }

}
