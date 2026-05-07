package chatbot.handler;

//--/ usado \--
//  CommandHandler

public interface Command {
    String execute(chatbot.entity.Message messageData);
}