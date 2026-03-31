// dto/openlibrary/OpenLibraryBook.java
package com.readsphere.dto.openlibrary;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class OpenLibraryBook {

    @JsonProperty("key")
    private String key; // "/works/OL45804W"

    @JsonProperty("title")
    private String title;

    @JsonProperty("author_name")
    private List<String> authorName;

    @JsonProperty("isbn")
    private List<String> isbn;

    @JsonProperty("subject")
    private List<String> subject;

    @JsonProperty("language")
    private List<String> language;

    @JsonProperty("first_publish_year")
    private Integer firstPublishYear;

    // Cover image ID — used to build cover URL
    @JsonProperty("cover_i")
    private Long coverId;

    @JsonProperty("number_of_pages_median")
    private Integer numberOfPages;
}