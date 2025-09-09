package com.uros.bioskop.services;

import com.uros.bioskop.dtos.UserDTO;
import com.uros.bioskop.entities.UserEntity;
import com.uros.bioskop.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

     @Autowired
     final UserRepo userRepo;

        @Autowired
        private PasswordEncoder passwordEncoder;

        public UserEntity registerUser(UserDTO userDto) {
            UserEntity user = new UserEntity();
            user.setFirstName(userDto.getFirstName());
            user.setLastName(userDto.getLastName());
            user.setUsername(userDto.getUsername());
            user.setEmail(userDto.getEmail());
            user.setPhoneNumber(userDto.getPhone());
            user.setPassword(passwordEncoder.encode(userDto.getPassword()));
            return userRepo.save(user);
        }
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public List<UserEntity> getAllUsers() {
        return userRepo.findAll();
    }

    public Optional<UserEntity> getUserById(Long id) {
        return userRepo.findById(id);
    }

    public UserEntity saveUser(UserEntity user) {
        return userRepo.save(user);
    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}
