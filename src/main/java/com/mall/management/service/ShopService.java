package com.mall.management.service;

import com.mall.management.entity.Shop;
import com.mall.management.repository.ShopRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;


import java.util.List;

@Service
public class ShopService {

    private final ShopRepository shopRepository;

    public ShopService(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    public List<Shop> getAllShops() {
        return shopRepository.findAll();
    }

    public Shop saveShop(Shop shop) {
        return shopRepository.save(shop);
    }
    // DELETE a shop by its ID
    public void deleteShopById(Long shopId) {
        shopRepository.deleteById(shopId);
    }

    // DELETE a shop by mall ID and shop ID
    public void deleteShopByMallAndShopId(Long mallId, Long shopId) {
        Optional<Shop> shopOpt = shopRepository.findById(shopId);
        if (shopOpt.isPresent() && shopOpt.get().getMall().getId().equals(mallId)) {
            shopRepository.deleteById(shopId);
        } else {
            throw new RuntimeException("Shop not found in this mall");
        }
    }
}
