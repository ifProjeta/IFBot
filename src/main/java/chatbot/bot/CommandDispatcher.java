package chatbot.bot;

import chatbot.handler.CommandHandler;

//--/ dependencias \--
// CommandHandler

//--/ Usado \--
// MainBot

public class CommandDispatcher {

    private CommandHandler handler;

    public CommandDispatcher(){
        this.handler = new CommandHandler();
    }
    
    public String dispatch(chatbot.entity.Message messageData) {
        String answer;
        
        //autenticar o usuario
        //verificar se ele existe
        //verificar se ele pode acessar resposta
        //se sim mandar a resposta do handler
        //se não falar que ele não tem permissão

        // if (!(isUserValid(messageData.getChatid()))) {
        //     return "usuario não autenticado, use o comando /start para autenticar";
        // }

        answer = this.handler.handle(messageData);
        
        return answer;
    }


    private boolean isUserValid (long userId){

        //verificar se o chatID existe no banco de dados
        //caso exista retorne true
        //senão retorne false
        //talvez substituir por o authservice

        return true;
    }

    private boolean hasUserPermission (long userId){

        //verificar a role do usuario tem permissão para aquela resposta
        //talvez substituir por o authservice

        return false;
    }

}
