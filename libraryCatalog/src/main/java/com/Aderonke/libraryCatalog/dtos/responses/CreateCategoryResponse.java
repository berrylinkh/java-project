package com.Aderonke.libraryCatalog.dtos.responses;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class CreateCategoryResponse {
    private UUID id;
    private String categoryName;
}
