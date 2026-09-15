package org.skypro.skyshop.model.error;

public class ShopError {
    private final String code; // поле final
    private final String message; // поле final

    public ShopError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}