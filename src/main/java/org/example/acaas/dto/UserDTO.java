package org.example.acaas.dto;
import lombok.*;

import java.util.Set;

@Data
public class UserDTO {
    private int id;
    private String user;
    private Set<String> roles;
}
