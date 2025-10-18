package org.example.acaas;

import org.example.acaas.entity.Role;
import org.example.acaas.entity.User;
import org.example.acaas.repository.RoleRepository;
import org.example.acaas.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class DataInitializer {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    CommandLineRunner init() {
        return args -> {
            Role adminRole = roleRepository.findByName("ADMIN");
            if (adminRole == null) adminRole = roleRepository.save(new Role(null, "ADMIN"));

            Role userRole = roleRepository.findByName("USER");
            if (userRole == null) userRole = roleRepository.save(new Role(null, "USER"));

            // create the admin
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRoles(Set.of(adminRole));
                userRepository.save(admin);
            }
        };
    }
}
