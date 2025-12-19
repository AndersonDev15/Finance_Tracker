package com.finance.traker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


public class CategoryRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String name;
    @NotBlank(message = "El tipo de categoria es obligatorio")
    @Pattern(regexp =  "^(INCOME|EXPENSE)$", message = "El tipo de categoria debe ser INCOME o EXPENSE")
    private String type;
    @NotBlank(message = "El color es obligatorio")
    private String color;
    @NotBlank(message = "El icono es obligatorio")
    private String icon;

    public CategoryRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
