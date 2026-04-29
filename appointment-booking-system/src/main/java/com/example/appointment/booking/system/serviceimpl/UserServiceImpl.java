package com.example.appointment.booking.system.serviceimpl;

import com.example.appointment.booking.system.entity.User;
import com.example.appointment.booking.system.repo.UserRepo;
import com.example.appointment.booking.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public User register(User user) {
        return  userRepo.save(user);
    }


    public User login(User user) {
        return userRepo.save(user);
    }
}
