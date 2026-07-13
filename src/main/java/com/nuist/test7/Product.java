package com.nuist.test7;


import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class Product {
    private String name;
    private BigDecimal price;

    public static void main(String[] args) {

    }
}
