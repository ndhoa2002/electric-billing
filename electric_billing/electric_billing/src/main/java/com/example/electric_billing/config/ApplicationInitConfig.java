package com.example.electric_billing.config;

import java.util.HashSet;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.electric_billing.entity.Role;
import com.example.electric_billing.entity.User;
import com.example.electric_billing.repository.RoleRepository;
import com.example.electric_billing.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ApplicationInitConfig {

    UserRepository userRepository;
    PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository, RoleRepository roleRepository){
        log.info("Init application..........");
        return args -> {
            if(userRepository.findByUsername("Electrician").isEmpty()) {
                roleRepository.save(Role.builder()
                    .name("CUSTOMER")
                    .description("Customer role")
                    .build());


                Role electricianRole = roleRepository.save(Role.builder()
                    .name("ELECTRICIAN")
                    .description("Electrician role")
                    .build());

                var roles = new HashSet<Role>();
                roles.add(electricianRole);

                User user = User.builder()
                                .username("Electrician")
                                .password(passwordEncoder.encode("electrict"))
                                .roles(roles)
                                .build();

                userRepository.save(user);
                log.warn("electrician user has been created with default username : Electrician and password: electrict");
            }
        };
    }
}
