package com.patriciocontreras.restaurat_reservation_api.mapper;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.User;
import com.patriciocontreras.restaurat_reservation_api.dto.request.SignupRequestDTO;
import com.patriciocontreras.restaurat_reservation_api.dto.response.AuthResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.dto.response.UserProfileResponseDTO;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ModelMapper modelMapper;

    public User toUser(SignupRequestDTO signupRequestDTO) {
        return modelMapper.map(signupRequestDTO, User.class);
    }
//quede aca ver exoplicacion
    public UserProfileResponseDTO toUserProfileResponseDTO(User user) {
        return modelMapper.map(user, UserProfileResponseDTO.class);
    }

    public AuthResponseDTO toAuthResponseDTO (String token, UserProfileResponseDTO userProfile) {
        AuthResponseDTO authResponseDTO = new AuthResponseDTO();
        authResponseDTO.setToken(token);
        authResponseDTO.setUser(userProfile);

        return authResponseDTO;
    }
}
