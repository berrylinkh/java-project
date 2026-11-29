package com.Aderonke.libraryCatalog.data.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name="books")
@Setter
@Getter
public class Book {


    @Id
    @UuidGenerator
    private UUID id;

    @Column(unique = true,nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer year;

    @ManyToOne
    @JoinColumn(nullable = false, name = "author_name")
    private Author author;

    @ManyToOne
    @JoinColumn(nullable = false, name ="category_name")
    private Category category;
}
