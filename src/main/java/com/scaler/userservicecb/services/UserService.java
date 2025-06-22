package com.scaler.userservicecb.services;

import com.scaler.userservicecb.exceptions.*;
import com.scaler.userservicecb.models.Token;
import com.scaler.userservicecb.models.User;
import com.scaler.userservicecb.repositories.TokenRepository;
import com.scaler.userservicecb.repositories.UserRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;
    private TokenRepository tokenRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, TokenRepository tokenRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public User getUserById(Long userId) throws UserNotFoundException {
        // do all the checks
        Optional<User> optionalUser = userRepository.findById(userId);
        if(optionalUser.isEmpty()){
            throw new UserNotFoundException("User not found");
        }
        // do the core logic (this is the standard approach for all the service methods)
        User savedUser = optionalUser.get();
        return savedUser;
    }

    public User signUp(String name, String email, String password) throws UserAlreadyExistsException {
        // perform all the checks
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if(optionalUser.isPresent()){
            throw new UserAlreadyExistsException("User already exists");
        }

        // do the core logic
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setHashedPassword(bCryptPasswordEncoder.encode(password));

        User savedUser = userRepository.save(user);
        return savedUser;
    }

    public Token login(String email, String password) throws UserNotFoundException, InvalidPasswordException {
        // do all the checks
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if(optionalUser.isEmpty()){
            throw new UserNotFoundException("User"+email +"not found exception");
        }
        User user = optionalUser.get();
        if(!bCryptPasswordEncoder.matches(password, user.getHashedPassword())){
            throw new InvalidPasswordException("Invalid password");
        }
        // do the core logic
        // added plugins for token generation - Apache commons lang3
        Token token = new Token();
        String tokenValue = RandomStringUtils.randomAlphanumeric(30);
        token.setValue(tokenValue);
        token.setUser(user);
        // set expiry as next month
        Calendar calendar = Calendar.getInstance(); // automatically contains current time
        calendar.add(Calendar.DATE, 30);
        Date datePlus30Days = calendar.getTime();
        token.setExpiryDate(datePlus30Days);
        Token savedToken  = tokenRepository.save(token);
        return savedToken;
    }

    public Token logout(Long userId, String tokenValue) throws TokenAlreadyExpired {
        // do all the checks
        Optional<Token> optionalToken = tokenRepository.findByUserIdAndExpiryDateGreaterThanAndDeleted(userId, new Date(), false);
        if(optionalToken.isEmpty()){
            throw new TokenAlreadyExpired("token is already expired");
        }
        Token token = optionalToken.get();

        // do the core logic
        token.setDeleted(true);
        Token deletedToken = tokenRepository.save(token);
        return deletedToken;
    }

    public boolean validateToken(String tokenValue, Long userId) throws TokenAlreadyExpired, InvalidTokenArgument {
        // do all the checks
        Optional<Token> optionalToken = tokenRepository.findByUserIdAndExpiryDateGreaterThanAndDeleted(userId, new Date(), false);
        if(optionalToken.isEmpty()){
            throw new TokenAlreadyExpired("token is already expired");
        }
        Token tokenInDB = optionalToken.get();
        if(!tokenInDB.getValue().equals(tokenValue)){
            throw new InvalidTokenArgument("Invalid token");
        }
        return true;

    }
}
