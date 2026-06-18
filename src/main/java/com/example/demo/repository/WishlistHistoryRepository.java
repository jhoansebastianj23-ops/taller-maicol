package com.example.demo.repository;

import com.example.demo.entity.WishlistHistory;
import java.util.ArrayList;
import java.util.List;

public class WishlistHistoryRepository {

    private List<WishlistHistory> history = new ArrayList<>();

    public List<WishlistHistory> getAll() {
        return history;
    }

    public void save(WishlistHistory h) {
        history.add(h);
    }
}