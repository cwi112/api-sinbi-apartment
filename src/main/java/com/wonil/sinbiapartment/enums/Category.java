package com.wonil.sinbiapartment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Category {
    FAMOUS_RESTAURANT("맛집"),
    EXERCISE("운동"),
    SECONDHAND("중고거래");
    

    private final String name;
}
