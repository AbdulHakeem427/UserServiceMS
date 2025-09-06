package com.example.userservicecb.controllers;

import com.example.userservicecb.dtos.*;
import com.example.userservicecb.exceptions.*;
import com.example.userservicecb.dtos.*;
import com.example.userservicecb.dtos.enums.ResponseStatus;
import com.example.userservicecb.dtos.enums.TokenVerificationStatus;
import com.example.userservicecb.exceptions.*;
import com.example.userservicecb.models.Token;
import com.example.userservicecb.models.User;
import com.example.userservicecb.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable("id") Long userId) throws UserNotFoundException {
        User user = userService.getUserById(userId);
        UserDTO userDTO = new UserDTO(user);
        return userDTO;
    }

    @PostMapping("/signup")
    public SignUpResponseDTO signUp(@RequestBody SignUpRequestDTO requestDTO) throws UserAlreadyExistsException {
        User user = userService.signUp(requestDTO.getUserName(),requestDTO.getEmail(),requestDTO.getPassword());

        SignUpResponseDTO responseDTO = new SignUpResponseDTO();
        responseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        responseDTO.setMessage("User created successfully");

        return responseDTO;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO requestDTO) throws UserNotFoundException, InvalidPasswordException {
        Token token = userService.login(requestDTO.getEmail(), requestDTO.getPassword());

        LoginResponseDTO responseDTO = new LoginResponseDTO();
        responseDTO.setTokenValue(token.getValue());
        responseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        return responseDTO;
    }

    @PostMapping("/logout")
    public LogoutResponseDTO logout(@RequestBody LogoutRequestDTO requestDTO) throws TokenAlreadyExpired {
        Token deletedToken = userService.logout(requestDTO.getUserId(), requestDTO.getTokenValue() );

        LogoutResponseDTO responseDTO = new LogoutResponseDTO();
        responseDTO.setTokenHasBeenDeleted(deletedToken.isDeleted());
        responseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        return responseDTO;
    }

    @PostMapping("/validateToken")
    public ValidateTokenResponseDTO validateToken(@RequestBody ValidateTokenRequestDTO requestDTO) throws TokenAlreadyExpired, InvalidTokenArgument {
       boolean isValid =  userService.validateToken(requestDTO.getTokenValue(), requestDTO.getUserId());

       ValidateTokenResponseDTO responseDTO = new ValidateTokenResponseDTO();
       responseDTO.setResponseStatus(ResponseStatus.SUCCESS);
       responseDTO.setTokenVerificationStatus(isValid == true ? TokenVerificationStatus.VERIFIED : TokenVerificationStatus.MALICIOUS);
       return responseDTO;
    }
}
