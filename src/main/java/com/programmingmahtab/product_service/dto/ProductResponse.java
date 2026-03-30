package com.programmingmahtab.product_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@Builder // builder method
@AllArgsConstructor
@NoArgsConstructor


public class ProductResponse {

        private String id;
        private String name;
        private String description;
        private BigDecimal price;
    }

    // seperate the model entity and dto.
