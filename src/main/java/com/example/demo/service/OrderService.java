package com.example.demo.service;

import com.example.demo.web.dto.OrdenDTO;
import com.example.demo.web.dto.ProductoDTO;
import com.example.demo.web.dto.SucursalDTO;

public interface OrderService {

    OrdenDTO placeOrder(SucursalDTO sucursalDTO);

    OrdenDTO getOrder(Integer idOrder);

    void updatePriceProduct(ProductoDTO productoDTO);

}
