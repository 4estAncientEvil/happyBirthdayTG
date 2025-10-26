package com.example.happyBirthdayTG.person;

import com.example.happyBirthdayTG.gift.Gift;
import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

import java.time.Year;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Value
@Builder
//@Table
public class PersonEntity {
    @NonNull Long id;

     @NonNull String firstName;
     String middleName;
     @NonNull String lastName;
     String nickName;

     List<String> giftNotes;
     Map<Year, Map<PersonEntity, Gift>> receivedYearPersonGiftMap;

//     Boolean chatOwner;

     @NonNull Date birthday;
}
