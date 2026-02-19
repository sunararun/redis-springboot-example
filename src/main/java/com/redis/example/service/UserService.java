package com.redis.example.service;

import com.redis.example.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.Map;

@Service
public class UserService {
    private static final String CACHE_NAME = "users";
    @Autowired
    RedisTemplate<String,String> redisTemplate;
    @Autowired
    private ObjectMapper objectMapper;


    @Cacheable(value = CACHE_NAME, key = "#id")
    public User getUserById(Long id) {
      /*  User user = new User(id, "User " + id, "user" + id + "@example.com");
        String jsonString = objectMapper.writeValueAsString(user);
        redisTemplate.opsForValue().set("foo", jsonString);
        redisTemplate.opsForValue().setIfAbsent("foo",jsonString, Duration.ofMinutes(5));
        String jSon = redisTemplate.opsForValue().get("foo");
        User user1 = objectMapper.readValue(jSon, User.class);
        System.out.println("user1 is " + user1);*/

        try {
            Thread.sleep(2000); // 2-second delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return new User(id, "User " + id, "user" + id + "@example.com");
    }

    @CachePut(value = CACHE_NAME, key = "#user.id")
    public User createUser(User user) {
        // Simulate database save

        return new User(user.getId(), user.getName(), user.getEmail());
    }
   // @CachePut(value = CACHE_NAME, key = "#user.id")
      @Cacheable(value = CACHE_NAME, key = "#id")
    public User updateUser(Long id) {
        // Simulate database save
        User user = new User(id, "User " + id, "user" + id+ "@example.com");
        String jsonString = objectMapper.writeValueAsString(user);
        redisTemplate.opsForValue().set("foo",jsonString, Duration.ofMinutes(5));
        String jSon = redisTemplate.opsForValue().get("foo");
        User user1 = objectMapper.readValue(jSon, User.class);
        System.out.println("user1 is " + user1);

        redisTemplate.opsForValue().setIfAbsent("delete1",jsonString, Duration.ofMinutes(5));



        return new User(user.getId(), user.getName(), user.getEmail());
    }

   // @CachePut(value = CACHE_NAME, key = "#id")
    public User updateUser(Long id, User user) {
        // Simulate database update
        return new User(id, user.getName(), user.getEmail());
    }

    @CacheEvict(value = CACHE_NAME, key = "#id")
    public void deleteUser(Long id) {
        // Simulate database deletion
    }
    @CacheEvict(value = CACHE_NAME, key = "#id")
    public void deletedUser(Long id) {
      /*  String jSon = redisTemplate.opsForValue().getAndExpire("delete1", Duration.ofNanos(1));
        User user1 = objectMapper.readValue(jSon, User.class);

        System.out.println("Deleted value is " + user1);*/
        // Simulate database deletion
    }
}