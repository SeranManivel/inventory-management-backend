package com.inventory_managment_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SupplierRequest {

    @NotBlank(message = "Supplier name is required")
    private String name;

    @NotBlank(message = "Supplier email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Supplier phone is required")
    private String phone;

    private String address;
}
