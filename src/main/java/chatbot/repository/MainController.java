package chatbot.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import chatbot.entity.User;

@Controller 
@RequestMapping(path="/demo") 

public class MainController {
  @Autowired 

  private UserRepository userRepository;

  @PostMapping(path="/add") 
  public @ResponseBody String addNewUser (@RequestParam String name, @RequestParam String email, @RequestParam long chatId) {

    User n = new User(name, email, chatId);
    userRepository.save(n);
    return "Saved";
    
  }

  @GetMapping(path="/all")
  public @ResponseBody Iterable<User> getAllUsers() {
    return userRepository.findAll();
  }
}