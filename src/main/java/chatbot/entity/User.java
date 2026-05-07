package chatbot.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;



@Entity
@Data
public class User {
    
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)

    private @Nullable Integer id;
    private String name;
    private String email;
    private long chatId;

    public User(String name, String email, long chatId){
        this.name = name;
        this.email = email;
        this.chatId = chatId;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
    public long getChatId(){
        return chatId;
    }

    public void setId(Integer id) {
        this.id = id;
    }


}
