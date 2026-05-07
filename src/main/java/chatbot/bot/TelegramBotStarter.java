package chatbot.bot;

import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

import io.github.cdimascio.dotenv.Dotenv;

//cria o objeto do botTelegram
//registra o bot na api oficial do telegram
//entra na thread


//resto do fluxo do bot em MainBot

public class TelegramBotStarter {

    private static final Dotenv dotenv = Dotenv.load();
    private static final String botToken = dotenv.get("TELEGRAM_TOKEN");

    public static void botStart(){

        System.out.println("tentando iniciar bot");
        
        try {
            TelegramBotsLongPollingApplication botTelegramIfpr = new TelegramBotsLongPollingApplication();//cria o objeto do bot
            botTelegramIfpr.registerBot(botToken , new MainBot());

            System.out.println("bot iniciado com sucesso");
            Thread.currentThread().join();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}