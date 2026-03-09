package com.example.demo.web.dto;

import lombok.*;

import java.util.Date;
import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class OrdenDTO {

    private Integer idOrder;
    private Date fecha;
    private Double total;
    private List<ProductoDTO> productos;

}
