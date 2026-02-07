package se.jensen.elias.projectmanagementapp.user;

import org.springframework.stereotype.Service;
import se.jensen.elias.projectmanagementapp.user.dto.UserRequestDTO;
import se.jensen.elias.projectmanagementapp.user.dto.UserResponseDTO;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponseDTO registerUser(UserRequestDTO userRequestDTO) {

        return userMapper.mapToDTO(userRepository.save(userMapper.mapToModel(userRequestDTO)));
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapToDTO)
                .toList();
    }
}
