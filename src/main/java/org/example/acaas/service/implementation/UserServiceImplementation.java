package org.example.acaas.service.implementation;

import org.example.acaas.dto.UserCreateDTO;
import org.example.acaas.dto.UserDTO;
import org.example.acaas.entity.Role;
import org.example.acaas.entity.User;
import org.example.acaas.mapper.UserMapper;
import org.example.acaas.repository.RoleRepository;
import org.example.acaas.repository.UserRepository;
import org.example.acaas.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public UserServiceImplementation(UserRepository userRepository,
                                     UserMapper userMapper,
                                     PasswordEncoder passwordEncoder,
                                     RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    @Override
    public UserDTO createUser(UserCreateDTO dto) {
        // check if username already exists
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            System.out.println("This username already exists: ");
            throw new RuntimeException("Username already exists");
        }

        User user = userMapper.toEntity(dto);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Role defaultRole = roleRepository.findByName("USER");

        if (defaultRole == null)
            defaultRole = roleRepository.save(new Role(null, "USER"));

        user.setRoles(Set.of(defaultRole));

        User savedUser = userRepository.save(user);

        return userMapper.toDTO(savedUser);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDTO)
                .toList();
    }

    @Override
    public void deleteUser(int id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User with id " + id + " doesn't exist!");
        }
    }
}
