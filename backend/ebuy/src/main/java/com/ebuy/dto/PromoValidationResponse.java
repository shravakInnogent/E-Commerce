package com.ebuy.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PromoValidationResponse {
    private boolean valid;
    private  Integer discount ;
    private String code;
    private String message;
}
