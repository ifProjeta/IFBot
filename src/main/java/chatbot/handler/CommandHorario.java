package chatbot.handler;

//--/ dependecias \--
// CommandHandler

public class CommandHorario implements Command{
    
    public String execute(chatbot.entity.Message messageData){
        
        return "você não tem acesso a nenhum horario!";
    }
}
