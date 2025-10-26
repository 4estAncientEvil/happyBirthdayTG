package com.example.happyBirthdayTG.person;

import com.example.happyBirthdayTG.gift.Gift;
import lombok.*;

import java.time.Year;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Value
@Builder
public class Person {
    @NonNull Long id;

     @NonNull String firstName;
     String middleName;
     @NonNull String lastName;
     String nickName;

     List<String> giftNotes;
     Map<Year, Map<Person, Gift>> receivedYearPersonGiftMap;

//     Boolean chatOwner;

     @NonNull Date birthday;
}
