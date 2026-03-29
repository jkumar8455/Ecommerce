package com.jkc.services.impl;


import com.jkc.dtos.UserDTO;
import com.jkc.entities.Users;
import com.jkc.exceptions.UserAlreadyExistException;
import com.jkc.mapper.UserMapper;
import com.jkc.repo.UserRepo;
import com.jkc.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private UserRepo userRepo;

    private UserMapper userMapper;

    @Override
    public UserDTO registerUser(UserDTO userDTO) {
        Users user = userMapper.toEntity(userDTO);
        user.setPassword(new BCryptPasswordEncoder(12).encode(user.getPassword()));
        Users savedUser = null;
        try {
            savedUser = userRepo.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new UserAlreadyExistException("User Already Exist with given username");
        }
        return userMapper.toDto(savedUser);
    }
}
