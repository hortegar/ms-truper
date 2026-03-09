package com.example.demo.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class ProductoDTO {

    private Integer idProducto;
    private String codigo;
    private String descripcion;
    private Double precio;

}
