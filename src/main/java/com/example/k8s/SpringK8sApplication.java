package com.example.k8s;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication @RestController public class SpringK8sApplication {
    public static void main(String[] args){ SpringApplication.run(SpringK8sApplication.class, args); }
    @GetMapping("/") public Map<String, String> home(){ return Map.of("app", "spring-boot-k8s", "status", "UP"); }
    @GetMapping("/owners") public List<Map<String, String>> owners(){ return List.of(Map.of("id","1","name","Yassine Lahsaini"), Map.of("id","2","name","Sara Alaoui")); }
}
