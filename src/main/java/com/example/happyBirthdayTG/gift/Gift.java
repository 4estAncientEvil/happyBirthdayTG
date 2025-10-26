package com.example.happyBirthdayTG.gift;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
public class Gift {
    private @NonNull Long id;

    private @NonNull String name;
    private String description;

    private Double priceUAH;
    private Double priceUSD;

    private @NonNull Category category;

    @AllArgsConstructor
    public enum Category {
        CERTIFICATE("CERTIFICATE"),
        OTHER("OTHER");

        public final String name;
    }
}
