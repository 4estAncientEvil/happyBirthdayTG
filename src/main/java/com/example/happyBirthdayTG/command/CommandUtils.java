package com.example.happyBirthdayTG.command;

import com.example.happyBirthdayTG.person.Person;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class CommandUtils {

    static SendMessage processCommand(Long chatId, String command, String firstName) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        switch (command){
            case "/start":
				sendMessage.setText(processStartCommand(firstName));
            case "/help":
                break;
            case "/person":
                sendMessage.setText("Add or select needed person:");
                sendMessage.setReplyMarkup(createButtons(getAllPersons()));
        }
        return sendMessage;
    }

    static String processStartCommand(String name) {
        return String.format("Hello %s! This app serves as birthday reminder and gift helper.", name);
    }

    static InlineKeyboardMarkup createButtons(List<Person> personList) {
        List<List<InlineKeyboardButton>> inlineKeyboardButtons = personList.stream().map(person -> {
            return createRowButtons(person);
        }).toList();
        return new InlineKeyboardMarkup(inlineKeyboardButtons);
    }

    static List<InlineKeyboardButton> createRowButtons(Person person) {
        InlineKeyboardButton inlineKeyboardButton = createInlineKeyboardButton(person);
        List<InlineKeyboardButton> rowInline = List.of(inlineKeyboardButton);
        return rowInline;
    }

    static InlineKeyboardButton createInlineKeyboardButton(Person person) {
        return InlineKeyboardButton.builder()
                .text(person.getLastName() + " " + person.getFirstName() + " | " + person.getBirthday())
                .callbackData(person.getId().toString()).build();
    }

    static List<Person> getAllPersons() {
        return List.of(
                Person.builder()
                        .id(1L)
                        .firstName("Diss")
                        .lastName("Sidd")
                        .birthday(Date.valueOf(LocalDate.parse("1999-09-21")))
                        .build(),
                Person.builder()
                        .id(2L)
                        .firstName("Daryna")
                        .lastName("Halaichuck")
                        .birthday(Date.valueOf(LocalDate.parse("1999-03-22")))
                        .build());
    }

//    static SendMessage prepareSendMessage() {
//        return new
//    }
}
