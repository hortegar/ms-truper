package com.example.demo.service.impl;

import com.example.demo.repository.OrdenRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.SucursalRepository;
import com.example.demo.repository.model.Orden;
import com.example.demo.repository.model.Producto;
import com.example.demo.repository.model.Sucursal;
import com.example.demo.service.OrderService;
import com.example.demo.web.dto.OrdenDTO;
import com.example.demo.web.dto.ProductoDTO;
import com.example.demo.web.dto.SucursalDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {

    private final SucursalRepository sucursalRepository;
    private final OrdenRepository ordenRepository;
    private final ProductoRepository productoRepository;

    @Override
    public OrdenDTO placeOrder(SucursalDTO sucursalDTO) {

        Sucursal sucursal = new Sucursal();
        sucursal.setNombre(sucursalDTO.getNombre());

        Set<Orden> ordenes = sucursalDTO.getOrdenes().stream().map(o -> {
            Orden orden = new Orden();
            orden.setSucursal(sucursal);
            orden.setFecha(new Date());
            Set<Producto> productos = o.getProductos().stream().map(p -> {
                Producto producto = new Producto();
                producto.setOrden(orden);
                producto.setCodigo(p.getCodigo());
                producto.setDescripcion(p.getDescripcion());
                producto.setPrecio(p.getPrecio());
                return producto;
            }).collect(Collectors.toSet());
            orden.setProductos(productos);
            orden.setTotal(productos.stream().
                    map(Producto::getPrecio).reduce(0.0, (element1, element2) -> element1 + element2));
            return orden;
        }).collect(Collectors.toSet());

        sucursal.setOrdenes(ordenes);

        Sucursal newSucursal = sucursalRepository.save(sucursal);
        for (Orden orden : newSucursal.getOrdenes()) {
            return toDomain(orden);
        }
        return new OrdenDTO();
    }

    @Override
    public OrdenDTO getOrder(Integer idOrder) {
        Optional<Orden> ordenEntity = ordenRepository.findById(idOrder);
        if(ordenEntity.isPresent()){
          return toDomain(ordenEntity.get());
        }
        throw new RuntimeException("Orden no encontrada!");
    }

    private OrdenDTO toDomain(Orden orden){
        OrdenDTO dto = new OrdenDTO();
        dto.setIdOrder(dto.getIdOrder());
        dto.setFecha(orden.getFecha());
        dto.setTotal(orden.getTotal());
        dto.setProductos(orden.getProductos().stream().map(p -> {
            ProductoDTO producto = new ProductoDTO();
            producto.setIdProducto(p.getProductoId());
            producto.setDescripcion(p.getDescripcion());
            producto.setCodigo(p.getCodigo());
            producto.setPrecio(p.getPrecio());
            return producto;
        }).collect(Collectors.toList()));
        return dto;
    }

    @Override
    public void updatePriceProduct(ProductoDTO productoDTO) {
        Producto producto = productoRepository.findById(productoDTO.getIdProducto()).orElseThrow(() ->
            new RuntimeException("Producto no encontrado!"));
        producto.setPrecio(productoDTO.getPrecio());
        productoRepository.save(producto);
    }
}
