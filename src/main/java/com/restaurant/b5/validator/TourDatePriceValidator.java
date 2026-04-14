package com.restaurant.b5.validator;

import com.restaurant.b5.model.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TourDatePriceValidator implements ConstraintValidator<TourDatePrice, TourDto> {

    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        LocalDate startDate = value.getStartDate();
        LocalDate endDate = value.getEndDate();
        if (startDate != null && endDate != null && !endDate.isAfter(startDate)) {
            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
            valid = false;
        }

        BigDecimal adultPrice = value.getAdultPrice();
        BigDecimal childPrice = value.getChildPrice();
        if (adultPrice != null && childPrice != null && childPrice.compareTo(adultPrice) > 0) {
            context.buildConstraintViolationWithTemplate("Giá trẻ em phải nhỏ hơn hoặc bằng giá người lớn")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}

