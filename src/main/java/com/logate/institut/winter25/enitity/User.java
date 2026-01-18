package com.logate.institut.winter25.enitity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class User {

    private Integer id;
    private String name;
    private String surname;
    private String username;
    private Integer age;

}
