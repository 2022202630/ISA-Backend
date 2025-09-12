package com.uros.bioskop.controllers;

import com.uros.bioskop.entities.CartEntity;
import com.uros.bioskop.security.JwtUtil;
import com.uros.bioskop.services.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final JwtUtil jwtUtil;

    public CartController(CartService cartService, JwtUtil jwtUtil) {
        this.cartService = cartService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/add")
    public CartEntity addToCart(@RequestHeader("Authorization") String authHeader,
                                @RequestBody Map<String, Long> request) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        Long movieId = request.get("movieId");
        return cartService.addToCart(username, movieId);
    }


    @GetMapping
    public List<CartEntity> getCart(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        return cartService.getCart(username);
    }

    @DeleteMapping("/remove/{movieId}")
    public void removeFromCart(@RequestHeader("Authorization") String authHeader,
                               @PathVariable Long movieId) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        cartService.removeFromCart(username, movieId);
    }

    @DeleteMapping("/clear")
    public void clearCart(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        cartService.clearCart(username);
    }
}
