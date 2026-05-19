package org.example.session5_bai4.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tên sản phẩm
    @NotBlank(message = "Name không được để trống")
    private String name;

    // Giá sản phẩm
    @NotNull(message = "Price không được để trống")
    private Double price;
}
