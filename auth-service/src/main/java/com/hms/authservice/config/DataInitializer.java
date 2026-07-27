package com.hms.authservice.config;

import com.hms.authservice.entity.Role;
import com.hms.authservice.entity.User;
import com.hms.authservice.repository.RoleRepository;
import com.hms.authservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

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

    @Override
    public void run(String... args) {

        Role superAdminRole = roleRepository.findByRoleName("SUPER_ADMIN")
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setRoleName("SUPER_ADMIN");
                    role.setDescription("System Super Administrator");
                    return roleRepository.save(role);
                });

        Role doctorRole = roleRepository.findByRoleName("DOCTOR")
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setRoleName("DOCTOR");
                    role.setDescription("Doctor");
                    return roleRepository.save(role);
                });

        if (!userRepository.existsByUsername("chiefdoctor")) {

            User user = new User();

            user.setUsername("chiefdoctor");
            user.setPassword(passwordEncoder.encode("admin123"));
            user.setEmail("chiefdoctor@hospital.com");
            user.setMobile("9999999999");
            user.setEnabled(true);

            user.setRoles(Set.of(superAdminRole, doctorRole));

            userRepository.save(user);
        }
    }
}