package chatbot.config;

import io.github.cdimascio.dotenv.Dotenv;

public class Config {

    Dotenv dotenv = Dotenv.load();
    //carrega e permite o acesso as variaveis do .env

    public String getBotToken() {
        return dotenv.get("BOT_TOKEN");
    }

    
}
