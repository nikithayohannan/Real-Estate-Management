package com.example.Real_Estate.config;

import com.example.Real_Estate.model.Role;
import com.example.Real_Estate.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;

@Configuration
public class RoleDataLoader {
    @Bean
    public CommandLineRunner loadRoles(RoleRepository repo) {
        return args -> {
            for (String name : new String[]{"ADMIN","AGENT","CUSTOMER"}) {
                repo.findByName(name)
                        .orElseGet(() -> repo.save(new Role(name)));
            }
        };
    }
}
