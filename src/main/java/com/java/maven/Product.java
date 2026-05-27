package com.java.maven;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder


public class Product {
    private int id;
    private String name;
    private int maxRetailPrice;
    private String category;
    private String company;
    private StockAvailability stockAvailability;
}
