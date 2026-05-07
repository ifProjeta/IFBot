package chatbot.repository;

//import externo
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import chatbot.entity.User;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {



}