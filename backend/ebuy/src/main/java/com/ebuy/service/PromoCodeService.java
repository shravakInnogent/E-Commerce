package com.ebuy.service;


import com.ebuy.dto.PromoValidationResponse;
import com.ebuy.model.PromoCode;
import com.ebuy.repository.PromoCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PromoCodeService {

    @Autowired
    PromoCodeRepository promoCodeRepository;
        public PromoValidationResponse validatePromoCode(String code) {
            PromoCode promoCode = promoCodeRepository.findByCodeAndActiveTrue(code);
            if (promoCode == null) {
                return new PromoValidationResponse(false, 0, code, "Invalid promo code");
            }
            LocalDateTime now = LocalDateTime.now();

            if (now.isBefore(promoCode.getValidFrom())) {
                return new PromoValidationResponse(false, 0, code, "Promo code is not yet valid"
                );
            }

            if (now.isAfter(promoCode.getValidUntil())) {
                return new PromoValidationResponse(
                        false,
                        0,
                        code,
                        "Promo code has expired"
                );
            }

            return new PromoValidationResponse(
                    true,
                    promoCode.getDiscount(),
                    code,
                    "Promo code applied successfully!"
            );
        }
    }
