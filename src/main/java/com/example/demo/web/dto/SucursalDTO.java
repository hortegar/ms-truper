package com.example.demo.web.dto;

import lombok.*;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class SucursalDTO {

    private String nombre;
    @NonNull
    private List<OrdenDTO> ordenes;

}
