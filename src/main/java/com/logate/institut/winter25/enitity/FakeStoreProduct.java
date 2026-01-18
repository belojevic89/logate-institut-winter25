package com.logate.institut.winter25.enitity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class FakeStoreProduct {

    private Integer id;
    private String title;
    private Double price;
    private String description;
    private String category;
    private String image;
}

