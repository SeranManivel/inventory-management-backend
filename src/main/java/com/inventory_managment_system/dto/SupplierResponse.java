package com.inventory_managment_system.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierResponse {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private String address;

    private Boolean active;
}
