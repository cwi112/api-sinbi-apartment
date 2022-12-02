package com.wonil.sinbiapartment.model.meeting;

import com.wonil.sinbiapartment.enums.Category;
import com.wonil.sinbiapartment.interfaces.CommonModelBuilder;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MeetingCategoryItem {
    private String categories;

    private MeetingCategoryItem(MeetingCategoryItemBuilder builder) {
        this.categories = builder.categories;
    }

    public static class MeetingCategoryItemBuilder implements CommonModelBuilder<MeetingCategoryItem> {

        private final String categories;

        public MeetingCategoryItemBuilder(Category category) {
            this.categories = category.getName();
        }

        @Override
        public MeetingCategoryItem build() {
            return new MeetingCategoryItem(this);
        }
    }
}
