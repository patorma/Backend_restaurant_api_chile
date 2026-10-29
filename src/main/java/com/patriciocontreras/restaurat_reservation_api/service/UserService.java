package com.patriciocontreras.restaurat_reservation_api.service;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.User;
import com.patriciocontreras.restaurat_reservation_api.domain.enums.Role;
import com.patriciocontreras.restaurat_reservation_api.dto.request.AuthRequestDTO;
import com.patriciocontreras.restaurat_reservation_api.dto.request.SignupRequestDTO;
import com.patriciocontreras.restaurat_reservation_api.dto.response.AuthResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.dto.response.UserProfileResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.exception.ResourceNotFoundException;
import com.patriciocontreras.restaurat_reservation_api.mapper.UserMapper;
import com.patriciocontreras.restaurat_reservation_api.repository.UserRepository;
import com.patriciocontreras.restaurat_reservation_api.security.TokenProvider;
import lombok.RequiredArgsConstructor;
import com.patriciocontreras.restaurat_reservation_api.exception.BadRequestExeption;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    private final TokenProvider tokenProvider;
    private final AuthenticationManagerBuilder authenticateManagerBuilder;

    //se recuperan las credenciales en el inicio de sesion
    @Transactional(readOnly = true)
    public AuthResponseDTO signIn(AuthRequestDTO authRequest) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                authRequest.getEmail(),
                authRequest.getPassword()
        );
        Authentication authentication = authenticateManagerBuilder.getObject().authenticate(authenticationToken);
        //asignamos ese usuario que quiere iniciar sesion a un token en el contexto de
        //spring security
        SecurityContextHolder.getContext().setAuthentication(authentication);

        //creamos el token que se hace en un proceso de inicio de sesion
        String accessToken = tokenProvider.createAccessToken(authentication);
        //se hace busqueda de usuario por correo  para garantizar que sea el correcto
        UserProfileResponseDTO userProfileDTO = findByEmail(authRequest.getEmail());
//con lo anterior retornamos las respuestas
        return userMapper.toAuthResponseDTO(accessToken, userProfileDTO);
    }


    //registro usuario
    @Transactional
    public UserProfileResponseDTO signup(SignupRequestDTO signupFormDTO) {
        boolean emailAlreadyExists = userRepository.existsByEmail(signupFormDTO.getEmail());

        if (emailAlreadyExists) {
            throw new BadRequestExeption("El email ya está siendo usado por otro usuario.");
        }

        User user = userMapper.toUser(signupFormDTO);
        user.setPassword(passwordEncoder.encode(signupFormDTO.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);

        return userMapper.toUserProfileResponseDTO(user);
    }


    @Transactional(readOnly = true)
    public UserProfileResponseDTO findByEmail(String email) {
        User user = userRepository.findOneByEmail(email)
                .orElseThrow(ResourceNotFoundException::new);

        return userMapper.toUserProfileResponseDTO(user);
    }

}
