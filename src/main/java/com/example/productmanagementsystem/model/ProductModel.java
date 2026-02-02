package com.example.productmanagementsystem.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="products")
public class ProductModel {
    @Id
    private String id;
    @NotBlank(message = "Name cannot be null")
    private String name;
    @Min(value = 1,message = "Price must at least 1")
    @Max(value= 200000,message = "Price is atmost 2lakhs")
    private String price;
    private int productQuantity;

}
