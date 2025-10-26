package com.example.happyBirthdayTG.command;

import com.example.happyBirthdayTG.config.BotConfig;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import static com.example.happyBirthdayTG.command.CommandUtils.*;

@Component
@AllArgsConstructor
public class TelegramBot extends TelegramLongPollingBot {
	private final BotConfig botConfig;

	@Override
	public void onUpdateReceived(Update update) {
		if (update.hasMessage()) processMessage(update);
		else if (update.hasCallbackQuery()) processCallbackQuery(update);
	}

	private void processMessage(Update update) {
		var chatId = update.getMessage().getChatId();
		var command = update.getMessage().getText();
		var firstName = update.getMessage().getChat().getFirstName();

		SendMessage sendMessage = processCommand(chatId, command, firstName);
		sendAnswer(sendMessage);
	}

	private void processCallbackQuery(Update update) {
		var chatId = update.getCallbackQuery().getMessage().getChatId().toString();
		var command = update.getCallbackQuery().getData();

//		SendMessage sendMessage = processCommand(chatId, command);
	}

	void sendAnswer(SendMessage sendMessage) {
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

	@Override
	public void onRegister() {
		System.out.println("HappyBirthdayTGBot is UP!");
	}

	@Override
	public String getBotUsername() {
		return botConfig.getBotName();
	}

	public String getBotToken() {
		return botConfig.getBotToken();
	}
}
