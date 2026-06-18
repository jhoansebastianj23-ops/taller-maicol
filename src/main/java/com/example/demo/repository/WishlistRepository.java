package com.example.demo.repository;

import com.example.demo.entity.Wishlist;
import java.util.ArrayList;
import java.util.List;

public class WishlistRepository {

    private List<Wishlist> wishlist = new ArrayList<>();

    public List<Wishlist> getAll() {
        return wishlist;
    }

    public void save(Wishlist wish) {
        wishlist.add(wish);
    }

    public void delete(Long id) {
        wishlist.removeIf(w -> w.getId().equals(id));
    }
}