package com.example.demo.service;

import com.example.demo.entity.Wishlist;
import com.example.demo.entity.WishlistHistory;
import com.example.demo.repository.WishlistRepository;
import com.example.demo.repository.WishlistHistoryRepository;
import java.util.List;

public class WishlistService {

    private WishlistRepository repository = new WishlistRepository();
    private WishlistHistoryRepository historyRepository = new WishlistHistoryRepository();

    
    public List<Wishlist> getWishlist() {
        return repository.getAll();
    }

    
    public void addWish(Wishlist wish) {
        repository.save(wish);

        
        WishlistHistory history = new WishlistHistory(wish.getId(), wish.getProductId());
        historyRepository.save(history);
    }

    
    public void deleteWish(Long id) {
        repository.delete(id);
    }

    
    public List<WishlistHistory> getHistory() {
        return historyRepository.getAll();
    }
}