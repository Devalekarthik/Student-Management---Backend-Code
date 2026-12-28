
package com.karthikPratice.studentManagement.service.impl;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.karthikPratice.studentManagement.model.Users;
import com.karthikPratice.studentManagement.repository.UsersRepository;

@Service
public class UserServiceImpl implements UserDetailsService {

    private final UsersRepository usersRepository;

    public UserServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {

        Users users = usersRepository.findByUserName(userName)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found with userName: " + userName));

        return User.withUsername(users.getUserName())
                .password(users.getPassword())
                .authorities(new SimpleGrantedAuthority(users.getRole()))
                .disabled(!users.isActive())
                .build();
    }
}
