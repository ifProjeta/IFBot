package chatbot.handler;

import chatbot.repository.MainController;

//--/ dependecias \--
// CommandHandler

public class CommandTest implements Command{

    MainController mainController = new MainController();

    public String execute(chatbot.entity.Message messageData) {
        String[] text = messageData.getText();
        String answer = "Comando: " + text[0] +  " com " + text.length + "  parametros";

        for (String string : text) {
          answer +=  " "  + string;   
        }

        mainController.addNewUser("jose", "jose@gmail.com", messageData.getChatid());

        return answer;
    }
}

