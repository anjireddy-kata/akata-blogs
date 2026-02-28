package com.techmonks.blogs.orders.internal;

import com.techmonks.blogs.infrastructure.annotation.RequiresFeature;
import com.techmonks.blogs.orders.api.WishlistApi;
import com.techmonks.blogs.orders.model.Item;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api")
@RequiresFeature("WISHLIST_FEATURE")
class WishlistController implements WishlistApi {

    private final Map<String, List<Item>> wishlists = new ConcurrentHashMap<>();

    @Override
    public ResponseEntity<List<Item>> getWishlistItems(String userId) {
        return ResponseEntity.ok(wishlists.getOrDefault(userId, Collections.emptyList()));
    }

    @Override
    public ResponseEntity<Void> addItemToWishlist(String userId, Item item) {
        wishlists.computeIfAbsent(userId, k -> new ArrayList<>()).add(item);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    public ResponseEntity<Void> removeItemFromWishlist(String userId, String itemId) {
        List<Item> wishlist = wishlists.get(userId);
        if (wishlist != null) {
            wishlist.removeIf(i -> itemId.equals(i.getId()));
        }
        return ResponseEntity.noContent().build();
    }
}
