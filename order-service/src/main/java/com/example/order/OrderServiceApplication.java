package com.example.order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;
@SpringBootApplication @RestController @RequestMapping("/orders") public class OrderServiceApplication { public static void main(String[] a){ SpringApplication.run(OrderServiceApplication.class, a); } @Bean public RestTemplate rt(){ return new RestTemplate(); } @Value("${USER_SERVICE_URL:http://localhost:8081}") String userUrl; @Value("${PRODUCT_SERVICE_URL:http://localhost:8082}") String prodUrl; private final RestTemplate rt = new RestTemplate(); @GetMapping public Map<String,Object> all(){ return Map.of("users", rt.getForObject(userUrl+"/users", Object.class), "products", rt.getForObject(prodUrl+"/products", Object.class)); } }
