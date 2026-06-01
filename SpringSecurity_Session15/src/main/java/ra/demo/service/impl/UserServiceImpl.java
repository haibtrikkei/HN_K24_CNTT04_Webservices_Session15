package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.demo.model.dto.request.UserDTO;
import ra.demo.model.entity.Users;
import ra.demo.repository.UserRepository;
import ra.demo.service.UserService;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public Users registerUser(UserDTO userDTO) {
        Users users = objectMapper.convertValue(userDTO, Users.class);
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        return userRepository.save(users);
    }
}
