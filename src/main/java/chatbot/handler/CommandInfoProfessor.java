package chatbot.handler;

//--/ dependecias \--
// CommandHandler

public class CommandInfoProfessor implements Command{

    public String execute(chatbot.entity.Message messageData) {
        return "você não tem acesso a nenhum professor!";
    }
}
