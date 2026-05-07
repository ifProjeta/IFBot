package chatbot.service;

import java.util.List;

import chatbot.entity.User;

public interface UserService {

    //save
    User saveUser(User user);

    //read
    List<User> getAllUsers();

    //update
    User updateUser(User user, Integer id);

    //delete
    void deleteUser(Integer id);

}