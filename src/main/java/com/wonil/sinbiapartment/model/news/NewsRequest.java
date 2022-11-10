package com.wonil.sinbiapartment.model.news;

import com.wonil.sinbiapartment.enums.NewsState;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotNull;

@Getter
@Setter
public class NewsRequest {
    @NotNull
    @Length(min = 1, max = 20)
    @ApiModelProperty(required = true)
    private String title;

    @NotNull
    @Length(min = 1, max = 50)
    @ApiModelProperty(required = true)
    private String content;

}
