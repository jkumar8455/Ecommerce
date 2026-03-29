package com.jkc.services.impl;


import com.jkc.entities.Users;
import com.jkc.repo.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepo.findByUsername(username);
        if(user==null){
            System.out.println("User not found...");
            throw new UsernameNotFoundException("User not found with username :- "+username);
        }
        List<String> roles = user.getRoles();
        if(roles==null){
            roles=new ArrayList<>(List.of("USER"));
        }
        return User.builder()
                .username(username)
                .password(user.getPassword())
                .roles(roles.toArray(new String[0]))
                .build();
    }
}
