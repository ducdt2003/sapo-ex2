package com.sapo.edu.demo.util;

import com.sapo.edu.demo.dto.request.UserRequest;
import com.sapo.edu.demo.exception.InvalidInputException;
import org.apache.commons.lang3.StringUtils;

public class ValidateUtil {

    public static void validate(UserRequest req) throws InvalidInputException {

        if (StringUtils.isBlank(req.getName())) {
            throw new InvalidInputException("Tên không được để trống");
        }

        if (!StringUtils.isNumeric(req.getPhone())) {
            throw new InvalidInputException("SĐT phải là số");
        }

        if (req.getPhone().length() != 10) {
            throw new InvalidInputException("SĐT phải có 10 số");
        }
    }

    public static void validatePhone(String phone) throws InvalidInputException {

        if (StringUtils.isBlank(phone)) {
            throw new InvalidInputException("SĐT không được để trống");
        }

        if (!StringUtils.isNumeric(phone)) {
            throw new InvalidInputException("SĐT phải là số");
        }

        if (phone.length() != 10) {
            throw new InvalidInputException("SĐT phải có 10 số");
        }
    }
}