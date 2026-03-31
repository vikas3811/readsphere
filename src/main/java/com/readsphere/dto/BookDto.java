// BookDto.java
package com.readsphere.dto;

import com.readsphere.enums.Genre;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookDto {
    private String title;
    private String author;
    private String isbn;
    private Genre genre;
    private String language;
    private Integer publishedYear;
    private String coverImageUrl;
}

