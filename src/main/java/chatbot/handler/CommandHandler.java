package chatbot.handler;

import java.util.HashMap;
import java.util.Map;

//--/ dependecias \--
// Command

//--/ usado \--
//  CommandDispatcher

public class CommandHandler {
    private Map<String, Command> commands = new HashMap<>();//cria um tabela com o "texto do usuario", "classe resposta"

    public CommandHandler() {
        //se quiser adicionar um novo comando, adicione aqui
        //1-commands.put()
        //"o que o usuario ira escrever no telegram para ativar o comando"
        //new "classe onde estara as respostas para o comando"
        commands.put("/professor", new CommandInfoProfessor());
        commands.put("/horas", new CommandHorario());
        commands.put("/avisos", new aviso());
        commands.put("/teste", new CommandTest());
    }

    public String handle(chatbot.entity.Message messageData) {
        Command command = commands.get(messageData.getText()[0]);//procura o comando do usuario na tabela

        if (command != null) {
            return command.execute(messageData);//executa a classe resposta
        }
        return "Comando desconhecido";
    }
}