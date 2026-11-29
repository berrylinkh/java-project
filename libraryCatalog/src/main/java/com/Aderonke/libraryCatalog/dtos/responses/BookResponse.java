package com.Aderonke.libraryCatalog.dtos.responses;

import lombok.Getter;
import lombok.Setter;


import java.util.UUID;

@Setter
@Getter
public class BookResponse {
    private UUID id;
    private String title;
    private Integer year;
    private String authorName;
    private String categoryName;

}
