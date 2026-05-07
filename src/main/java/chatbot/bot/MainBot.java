package chatbot.bot;

import io.github.cdimascio.dotenv.Dotenv;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

//--/dependencias\--
//  TelegramBotStarter
//  CommandDispatcher
//  .env (localiza na root)
//  Message


import chatbot.entity.Message;

public class MainBot implements LongPollingSingleThreadUpdateConsumer{

    private static final Dotenv dotenv = Dotenv.load();//cria uma ligação com o arquivo .env
    private static final String botToken = dotenv.get("TELEGRAM_TOKEN");//acessa o arquivo .env e retorna a chave do bot telegram 
    private static final TelegramClient bot = new OkHttpTelegramClient(botToken); // cria um objeto do bot que serve para gerenciar requisições

    private CommandDispatcher commandDispatcher;//objeto que ira gerenciar todas as respostas
    public MainBot(){
        this.commandDispatcher = new CommandDispatcher();
    }
    
    @Override
    public void consume(Update update) {
    //função é ativada toda vez que o chat no qual roda a aplicação é ativado
    //a variavel update é onde esta guardado todas as informações da mensagem recebida
    
    if (update.hasMessage() && update.getMessage().hasText()) { //verifica se a mensagem que o usario mandou tem texto

        Message message = new Message(update);//cria um objeto da mensagem do usuario

        SendMessage botmessage = SendMessage //objeto de mensagem do bot
                .builder()
                .chatId(message.getChatid()) //define qual o id do chat que sera mandado a mensagem
                .text(this.commandDispatcher.dispatch(message))//campo onde é definido o texto que sera mandada ao usuario
                .build();
        try {

            bot.execute(botmessage);
            
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    }
}