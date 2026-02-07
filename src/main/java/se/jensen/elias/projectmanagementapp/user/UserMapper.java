package se.jensen.elias.projectmanagementapp.user;

import org.springframework.stereotype.Component;
import se.jensen.elias.projectmanagementapp.user.dto.UserRequestDTO;
import se.jensen.elias.projectmanagementapp.user.dto.UserResponseDTO;

@Component
public class UserMapper {
    public UserResponseDTO mapToDTO(UserEntity userModel) {
        return new UserResponseDTO(
                userModel.getId(),
                userModel.getUsername()
        );
    }

    public UserEntity mapToModel(UserRequestDTO userRequestDTO) {
        return new UserEntity(
                userRequestDTO.username(),
                userRequestDTO.password(),
                userRequestDTO.email()
        );
    }
}
