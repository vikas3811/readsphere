// dto/openlibrary/OpenLibrarySearchResponse.java
package com.readsphere.dto.openlibrary;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class OpenLibrarySearchResponse {

    // "docs" array from API response
    @JsonProperty("docs")
    private List<OpenLibraryBook> docs;

    @JsonProperty("numFound")
    private int numFound;
}