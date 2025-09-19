package com.mall.management.service;

import com.mall.management.entity.Mall;
import com.mall.management.repository.MallRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MallService {

    private final MallRepository mallRepository;

    public MallService(MallRepository mallRepository) {
        this.mallRepository = mallRepository;
    }

    public List<Mall> getAllMalls() {
        return mallRepository.findAll();
    }

    public Mall getMallById(Long id) {
        return mallRepository.findById(id).orElse(null);
    }

    public Mall saveMall(Mall mall) {
        return mallRepository.save(mall);
    }
    // DELETE a mall by ID
    public void deleteMallById(Long id) {
        mallRepository.deleteById(id);
    }
}
