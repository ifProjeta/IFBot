package chatbot.repository;

//import externo
import org.springframework.data.repository.CrudRepository;

import chatbot.entity.User;

public interface UserRepository extends CrudRepository<User, Integer> {

}