
package com.dungmount.book_service.query.model;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResDto {
    private String id;
    private String name;
    private String author;
    private Boolean isReady;
}