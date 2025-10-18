package org.example.acaas.service;
import org.example.acaas.dto.UserDTO;
import org.example.acaas.dto.UserCreateDTO;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
public interface UserService {
    UserDTO createUser(UserCreateDTO dto);
    List<UserDTO> getAllUsers();
    void deleteUser(int id);
}
