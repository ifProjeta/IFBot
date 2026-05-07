package chatbot.handler;

//--/ dependecias \--
// CommandHandler

public class CommandTest implements Command{

    public String execute(chatbot.entity.Message messageData) {
        String[] text = messageData.getText();
        String answer = "Comando: " + text[0] +  " com " + text.length + "  parametros";

        for (String string : text) {
          answer +=  " "  + string;   
        }  


        return answer;
    }
}

