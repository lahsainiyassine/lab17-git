package com.example.product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@SpringBootApplication @RestController @RequestMapping("/products") public class ProductServiceApplication { public static void main(String[] a){ SpringApplication.run(ProductServiceApplication.class, a); } private static final List<Map<String,Object>> PRODS = new ArrayList<>(List.of(Map.of("id",1,"name","Laptop","price",1200))); @GetMapping public List<Map<String,Object>> all(){ return PRODS; } }
