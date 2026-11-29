package com.Aderonke.libraryCatalog.data.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "authors")
@Setter
@Getter
public class Author {

    @Id
    @UuidGenerator
    private UUID id;


    @Column(nullable = false)
    private String name;
}
