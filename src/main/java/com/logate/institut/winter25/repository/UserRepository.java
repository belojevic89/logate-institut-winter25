package com.logate.institut.winter25.repository;

import com.logate.institut.winter25.dto.UserDto;
import com.logate.institut.winter25.enitity.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserRepository {


    public List<User> getAll() {
        List<User> userList = new ArrayList<>();

        User user = new User(1, "Stefan", "Radenovic", "sradenovic", 33);
        userList.add(user);

        User user1 = new User();
        user1.setId(2);
        user1.setName("Janko");
        user1.setSurname("Jankovic");
        user1.setUsername("jankovic");
        user1.setAge(22);
        userList.add(user1);

        User user3 = new User(3, "Marko", "Markovic", "mmarkovic", 33);
        userList.add(user3);

        return userList;
    }

    public User getById(Integer id) {
        List<User> userList = getAll();
        for(User user : userList) {
            if(user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    public List<User> getByAge(Integer age) {
        List<User> userList = getAll();
        List<User> responseList = new ArrayList<>();
        for(User user : userList) {
            if(user.getAge().equals(age)) {
                responseList.add(user);
            }
        }
        return responseList;
    }

    public User create(UserDto userDto) {
        User user = new User();
        user.setId(4);
        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setUsername(userDto.getUsername());
        user.setAge(userDto.getAge());

        return user;
    }
}
