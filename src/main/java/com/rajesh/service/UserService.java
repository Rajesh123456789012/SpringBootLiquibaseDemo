package com.rajesh.service;

import com.rajesh.entity.UserEntity;
import com.rajesh.mapper.UserMapper;
import com.rajesh.model.User;
import com.rajesh.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    public String saveEmployeeDetails(User user) {

        UserEntity userEntity = UserEntity.builder()
                .id(user.getId())
                .name(user.getName())
                .build();

        UserEntity e =  userRepository.save(userEntity);

        return e != null ? "Successfully saved employee details." : "try again";
    }

    public List<User> getAllUsers() {

      List<UserEntity> userEntities =  userRepository.findAll();

      return userMapper.mapEntitiesToDtos(userEntities);
    }
}
