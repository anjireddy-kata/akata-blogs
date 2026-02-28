package com.techmonks.blogs.orders.internal;

import com.techmonks.blogs.featureflags.FeatureFlags;
import com.techmonks.blogs.orders.api.WishlistApi;
import com.techmonks.blogs.orders.model.Item;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api")
class WishlistController implements WishlistApi {

    private final Map<String, List<Item>> wishlists = new ConcurrentHashMap<>();
    private final FeatureFlags featureFlags;

    public WishlistController(FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
    }

    @Override
    public ResponseEntity<List<Item>> getWishlistItems(String userId) {
        if (!featureFlags.isEnabled("WISHLIST_FEATURE")) {
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Wishlist feature is currently unavailable.");
        }

        return ResponseEntity.ok(wishlists.getOrDefault(userId, Collections.emptyList()));
    }

    @Override
    public ResponseEntity<Void> addItemToWishlist(String userId, Item item) {
        if (!featureFlags.isEnabled("WISHLIST_FEATURE")) {
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Wishlist feature is currently unavailable.");
        }

        wishlists.computeIfAbsent(userId, k -> new ArrayList<>()).add(item);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    public ResponseEntity<Void> removeItemFromWishlist(String userId, String itemId) {
        if (!featureFlags.isEnabled("WISHLIST_FEATURE")) {
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Wishlist feature is currently unavailable.");
        }

        List<Item> wishlist = wishlists.get(userId);
        if (wishlist != null) {
            wishlist.removeIf(i -> itemId.equals(i.getId()));
        }
        return ResponseEntity.noContent().build();
    }
}
