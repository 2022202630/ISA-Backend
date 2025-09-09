package com.uros.bioskop.services;

import com.uros.bioskop.entities.CartEntity;
import com.uros.bioskop.entities.MovieEntity;
import com.uros.bioskop.entities.UserEntity;
import com.uros.bioskop.repositories.CartRepo;
import com.uros.bioskop.repositories.MovieRepo;
import com.uros.bioskop.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CartService {

    private final CartRepo cartRepo;
    private final MovieRepo movieRepo;
    private final UserRepo userRepo;

    @Autowired
    public CartService(CartRepo cartRepo, MovieRepo movieRepo, UserRepo userRepo) {
        this.cartRepo = cartRepo;
        this.movieRepo = movieRepo;
        this.userRepo = userRepo;
    }

    public CartEntity addToCart(Long userId, Long movieId, LocalDateTime screeningTime, int seats) {
        UserEntity user = userRepo.findById(userId).orElseThrow();
        MovieEntity movie = movieRepo.findById(movieId).orElseThrow();

        CartEntity cart = new CartEntity();
        cart.setUser(user);
        cart.setMovie(movie);
        cart.setScreeningTime(screeningTime);
        cart.setSeats(seats);
        cart.setCheckedOut(false);

        return cartRepo.save(cart);
    }

    public CartEntity checkout(Long cartId) {
        CartEntity cart = cartRepo.findById(cartId).orElseThrow(() -> new RuntimeException("Cart item not found"));
        cart.setCheckedOut(true);
        return cartRepo.save(cart);
    }

    public List<CartEntity> getUserCart(Long userId) {
        return cartRepo.findByUserIdAndCheckedOutFalse(userId);
    }

    public List<CartEntity> getUserReservations(Long userId) {
        return cartRepo.findByUserIdAndCheckedOutTrue(userId);
    }
}
