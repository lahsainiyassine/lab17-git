package com.example.user;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@SpringBootApplication @RestController @RequestMapping("/users") public class UserServiceApplication { public static void main(String[] a){ SpringApplication.run(UserServiceApplication.class, a); } private static final List<Map<String,Object>> USERS = new ArrayList<>(List.of(Map.of("id",1,"name","Yassine"))); @GetMapping public List<Map<String,Object>> all(){ return USERS; } @PostMapping public Map<String,Object> add(@RequestBody Map<String,Object> u){ USERS.add(u); return u; } }
