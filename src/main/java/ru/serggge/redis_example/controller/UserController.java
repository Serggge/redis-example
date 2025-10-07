package ru.serggge.redis_example.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;
import ru.serggge.redis_example.entity.User;
import ru.serggge.redis_example.repository.UserRepository;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @PostMapping
    public User create(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping("/{id}")
    public Optional<User> find(@PathVariable("id") String userId) {
        return userRepository.findById(userId);
    }

}
