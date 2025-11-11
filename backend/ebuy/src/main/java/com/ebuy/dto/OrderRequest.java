package com.ebuy.dto;

import com.ebuy.model.Address;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderRequest {

    @NotEmpty(message= "Order must contain atleast one item")
    private List<OrderItemDTO> items;

    @Valid
    @NotNull(message = "Address is required")
    private Address address;

    private Integer discount =0;

    @NotNull(message = "Subtotal is required")
    private double subtotal;

    @NotNull(message = "Total is required")
    private double total;

    private String promoCode;

    @Data
    public static class OrderItemDTO {

        @NotNull(message = "Product ID is required")
        private Long productId;

        @NotNull(message = "Title is required")
        private String title;

        @NotNull(message = "Price is required")
        private Double price;

        @NotNull(message = "Quantity is required")
        private Integer quantity;

        private String image;

    }

}
