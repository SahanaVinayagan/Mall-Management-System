package com.mall.management.controller;

import com.mall.management.entity.Shop;
import com.mall.management.service.ShopService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shops")
public class ShopController {

    private final ShopService shopService;

    public ShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    @GetMapping
    public List<Shop> getAllShops() {
        return shopService.getAllShops();
    }

    @PostMapping
    public Shop createShop(@RequestBody Shop shop) {
        return shopService.saveShop(shop);
    }
 // DELETE a shop by shop ID
    @DeleteMapping("/{shopId}")
    public void deleteShopById(@PathVariable Long shopId) {
        shopService.deleteShopById(shopId);
    }

    // DELETE a shop by mall ID and shop ID
    @DeleteMapping("/mall/{mallId}/shop/{shopId}")
    public void deleteShopByMallAndShopId(@PathVariable Long mallId, @PathVariable Long shopId) {
        shopService.deleteShopByMallAndShopId(mallId, shopId);
    }

}
