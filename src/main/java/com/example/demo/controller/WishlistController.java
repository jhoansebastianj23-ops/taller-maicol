package com.example.demo.controller;

import com.example.demo.entity.Wishlist;
import com.example.demo.service.WishlistService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wishlist")
public class WishlistController {

    private WishlistService service = new WishlistService();

    @GetMapping
    public List<Wishlist> getWishlist() {
        return service.getWishlist();
    }

    @PostMapping
    public void addWish(@RequestBody Wishlist wish) {
        service.addWish(wish);
    }

    @DeleteMapping("/{id}")
    public void deleteWish(@PathVariable Long id) {
        service.deleteWish(id);
    }
}