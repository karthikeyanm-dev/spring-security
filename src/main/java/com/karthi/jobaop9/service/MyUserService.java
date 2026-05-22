package com.karthi.jobaop9.service;

import com.karthi.jobaop9.model.User;
import com.karthi.jobaop9.repo.UserRepo;
import com.karthi.jobaop9.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserService implements UserDetailsService {

    @Autowired
    public UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user =  userRepo.findByUsername(username);
        if(user == null){
            System.out.println("The user not found...");
            throw  new UsernameNotFoundException("The user not found...");
        }
        return  new UserPrincipal(user);
    }
}
