package ru.serggge.redis_example.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@RedisHash("users")
@Data
public class User implements Serializable {

    @Id
    private String id;
    private String login;
    private String password;
}
