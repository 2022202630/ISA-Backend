package com.uros.bioskop.controllers;

import com.uros.bioskop.entities.CartEntity;
import com.uros.bioskop.services.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<CartEntity> addToCart(@RequestBody Map<String, Object> payload) {
        Long userId = Long.valueOf(payload.get("userId").toString());
        Long movieId = Long.valueOf(payload.get("movieId").toString());
        int seats = Integer.parseInt(payload.get("seats").toString());
        LocalDateTime screeningTime = LocalDateTime.parse(payload.get("screeningTime").toString());

        CartEntity cart = cartService.addToCart(userId, movieId, screeningTime, seats);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @PostMapping("/checkout/{id}")
    public ResponseEntity<CartEntity> checkout(@PathVariable Long id) {
        CartEntity cart = cartService.checkout(id);
        return ResponseEntity.ok(cart);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CartEntity>> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getUserCart(userId));
    }

    @GetMapping("/user/{userId}/history")
    public ResponseEntity<List<CartEntity>> getReservations(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getUserReservations(userId));
    }
}
