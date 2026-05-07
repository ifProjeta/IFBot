package chatbot.repository;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("chatbot.entity")
@EnableJpaRepositories("chatbot.repository")

public class AcessingData {

  public static void startDB(String[] args) {
    System.out.println("tentando iniciar bd");

    SpringApplication.run(AcessingData.class, args);
  }

}