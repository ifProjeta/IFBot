package chatbot.service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import chatbot.entity.User;
import chatbot.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    //update usuarios


    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return (List<User>) userRepository.findAll();
    }

    @Override
    public User updateUser(User user, Integer id) {
        User userDB = userRepository.findById(id).get();

        //poem nome no db
        if (Objects.nonNull(user.getName()) && !"".equalsIgnoreCase(user.getName())) {
            userDB.setName(user.getName());
        }

        //poem email no db
        if(Objects.nonNull(user.getEmail()) && !"".equalsIgnoreCase(user.getEmail())){
            userDB.setEmail(user.getEmail());
        }

        String userChatId = Long.toString(user.getChatId());
        //poem chatid
        if(Objects.nonNull(user.getChatId()) && !"".equalsIgnoreCase(userChatId)){
            userDB.setChatId(user.getChatId());
        }

        return userRepository.save(userDB);
       
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

}
