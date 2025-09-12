package com.uros.bioskop.services;

import com.uros.bioskop.entities.CartEntity;
import com.uros.bioskop.entities.MovieEntity;
import com.uros.bioskop.entities.UserEntity;
import com.uros.bioskop.repositories.CartRepo;
import com.uros.bioskop.repositories.MovieRepo;
import com.uros.bioskop.repositories.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepo cartRepo;
    private final UserRepo userRepo;
    private final MovieRepo movieRepo;

    public CartService(CartRepo cartRepo, UserRepo userRepo, MovieRepo movieRepo) {
        this.cartRepo = cartRepo;
        this.userRepo = userRepo;
        this.movieRepo = movieRepo;
    }

    public CartEntity addToCart(String username, Long movieId) {
        UserEntity user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        MovieEntity movie = movieRepo.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        CartEntity cartItem = new CartEntity();
        cartItem.setUser(user);
        cartItem.setMovie(movie);

        return cartRepo.save(cartItem);
    }

    public List<CartEntity> getCart(String username) {
        UserEntity user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return cartRepo.findByUser(user);
    }

    public void removeFromCart(String username, Long movieId) {
        UserEntity user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        cartRepo.findByUser(user).stream()
                .filter(item -> item.getMovie().getId().equals(movieId))
                .findFirst()
                .ifPresent(cartRepo::delete);
    }

    public void clearCart(String username) {
        UserEntity user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        cartRepo.deleteAll(cartRepo.findByUser(user));
    }
}
