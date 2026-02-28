package com.techmonks.blogs.orders.internal;

import com.techmonks.blogs.orders.api.ShoppingCartApi;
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
class ShoppingCartController implements ShoppingCartApi {

    private final Map<String, List<Item>> shoppingCarts = new ConcurrentHashMap<>();

    @Override
    public ResponseEntity<List<Item>> getCartItems(String userId) {
        return ResponseEntity.ok(shoppingCarts.getOrDefault(userId, Collections.emptyList()));
    }

    @Override
    public ResponseEntity<Void> addItemToCart(String userId, Item item) {
        shoppingCarts.computeIfAbsent(userId, k -> new ArrayList<>()).add(item);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    public ResponseEntity<Void> removeItemFromCart(String userId, String itemId) {
        List<Item> cart = shoppingCarts.get(userId);
        if (cart != null) {
            cart.removeIf(i -> itemId.equals(i.getId()));
        }
        return ResponseEntity.noContent().build();
    }
}
