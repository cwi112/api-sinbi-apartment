package com.wonil.sinbiapartment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Category {
    FAMOUS_RESTAURANT("맛집"),
    EXERCISE("운동"),
    SECONDHAND("중고거래"),
    BIKE_CLUB("바이크 동호회");
    

    private final String name;
}
