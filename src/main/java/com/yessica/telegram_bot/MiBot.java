package com.yessica.telegram_bot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class MiBot extends TelegramLongPollingBot {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Override
    public String getBotUsername() {
        return "yessicamata_bot";
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String mensaje = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();
            String nombreUsuario = update.getMessage().getFrom().getFirstName();

            SendMessage respuesta = new SendMessage();
            respuesta.setChatId(chatId.toString());
            respuesta.setText("Hola " + nombreUsuario + "! Dijiste: " + mensaje);

            try {
                execute(respuesta);
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }
}