package com.logate.institut.winter25.service;

import com.logate.institut.winter25.dto.UserDto;
import com.logate.institut.winter25.enitity.User;
import com.logate.institut.winter25.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAll() {
        List<User> userList = userRepository.getAll();
        return userList;
    }

    public User getById(Integer id) {
        User user = userRepository.getById(id);
        return user;
    }

    public List<User> getByAge(Integer age) {
        List<User> userList = userRepository.getByAge(age);
        return userList;
    }

    public User create(UserDto userDto) {
        return userRepository.create(userDto);
    }

    public User update(Integer id, UserDto userDto) {
        User user = userRepository.getById(id);
        if(user != null) {
            user.setAge(userDto.getAge());
            user.setUsername(userDto.getUsername());
            user.setName(userDto.getName());
            user.setSurname(userDto.getSurname());
        }
        return user;
    }
}
