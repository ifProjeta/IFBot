import chatbot.bot.TelegramBotStarter;
import chatbot.repository.AcessingData;
import io.github.cdimascio.dotenv.Dotenv;

//fluxo de codigo: https://www.canva.com/design/DAHId4hey1I/PourgDKPNxK5yZZkutCklQ

public class ApplicationInicializer {

    public static void main(String[] args){
    
        //AcessingData.startDB(args);
        //inicializa o banco de dados

        TelegramBotStarter.botStart();
        //inicia o bot do telegram

    }
}