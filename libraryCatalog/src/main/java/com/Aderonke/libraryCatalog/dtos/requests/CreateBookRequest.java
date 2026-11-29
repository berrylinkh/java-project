package com.Aderonke.libraryCatalog.dtos.requests;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class CreateBookRequest {

    private  String title;
    private Integer year;
    private UUID authorId;
    private UUID categoryId;

}
