package com.programmingmahtab.product_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(value = "product")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id // specific to MongoDB, indicates that this field is the primary key. it is primary ID
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
}
