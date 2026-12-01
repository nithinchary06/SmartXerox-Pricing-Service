package com.smartxerox.pricing.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;

public record PricingProfileRequest(
        @NotBlank @Pattern(regexp = "^[A-Z]{3}$") String currency,
        @NotNull @DecimalMin("0.00") BigDecimal bwInkPerPage,
        @NotNull @DecimalMin("0.00") BigDecimal colorInkPerPage,
        @NotNull @DecimalMin("0.00") BigDecimal paperPerA4Sheet,
        @NotNull @DecimalMin("1.00") BigDecimal a3Multiplier,
        @NotNull @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal taxPercent
) {}
