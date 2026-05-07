package chatbot.entity;

import org.telegram.telegrambots.meta.api.objects.Update;

//--/ Usado \--
//  MainBot

public class Message {

    private String[] text;
    private long chatid;
    private boolean iscommand;

    public Message(Update messageData){
        this.text = ExtractMessageText(messageData, text);
        this.chatid = ExtractChatID(messageData, chatid);
        this.iscommand = iscommand(messageData, iscommand);
    }

    
    public String[] ExtractMessageText(Update messageData, String[] text){//recebe a mensagem que o usuário mandou
        text = messageData.getMessage().getText().split(" ");
        
        return text;
    }

    public Long ExtractChatID(Update messageData, long chatId){//recebe o id do chat
        chatId = messageData.getMessage().getChatId();

        return chatId;
    }

    public boolean iscommand(Update messageData, boolean iscommand){//verifica se a mensagem é um comando
        iscommand = messageData.getMessage().isCommand();

        return iscommand;
    }


    public String[] getText() {
        return text;
    }


    public long getChatid() {
        return chatid;
    }


    public boolean getIscommand() {
        return iscommand;
    }
    


}
