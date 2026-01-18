package com.logate.institut.winter25.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserQuery {

    private String name;
    private String surname;
    private Integer age;
}
