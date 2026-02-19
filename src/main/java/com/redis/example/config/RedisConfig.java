package com.redis.example.config;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

//@Configuration
public class RedisConfig {

   // @Bean
   /* public RedisTemplate redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<Object,Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        // Use JSON serialization
       *//* Jackson2JsonRedisSerializer serializer =
                new Jackson2JsonRedisSerializer<>(Object.class);*//*

       ObjectMapper mapper = new ObjectMapper();
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
        mapper.activateDefaultTyping(
                LaissezFaireSubTypeValidator.instance,
                ObjectMapper.DefaultTyping.NON_FINAL
        );
       // serializer.setObjectMapper(mapper);

        // Key serializer
        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());

        // Value serializer
       *//* template.setValueSerializer(serializer);
        template.setHashValueSerializer(serializer);*//*

        template.afterPropertiesSet();
        return template;
    }*/
}/*Cache PatternsCache-Aside Pattern@Service
public class ProductService {

    private final ProductRepository repository;
    private final RedisTemplate redisTemplate;

    // Manual cache-aside implementation
    public Product getProduct(Long id) {
        String key = "product:" + id;

        // Try cache first
        Product cached = redisTemplate.opsForValue().get(key);
        if (cached != null) {
            return cached;
        }

        // Cache miss - fetch from DB
        Product product = repository.findById(id).orElse(null);

        // Store in cache
        if (product != null) {
            redisTemplate.opsForValue().set(key, product, Duration.ofMinutes(30));
        }

        return product;
    }
}Write-Through Pattern@Service*/
/*
public class OrderService {

    @CachePut(value = "orders", key = "#order.id")
    @Transactional
    public Order createOrder(Order order) {
        // Save to database
        Order saved = orderRepository.save(order);

        // Cache is updated automatically by @CachePut
        return saved;
    }
*/

