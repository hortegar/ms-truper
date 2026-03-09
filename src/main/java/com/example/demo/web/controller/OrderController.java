package com.example.demo.web.controller;

import com.example.demo.service.OrderService;
import com.example.demo.web.dto.OrdenDTO;
import com.example.demo.web.dto.ProductoDTO;
import com.example.demo.web.dto.SucursalDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("order/")
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<Void> saveOrder(@RequestBody SucursalDTO request){
        log.info("Inicia colocando orden...");
        try{
            orderService.placeOrder(request);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{idOrder}")
    public ResponseEntity<OrdenDTO> getOrder(@PathVariable Integer idOrder){
        log.info("Inicia Obteniendo orden...");
        try{
            return ResponseEntity.ok(orderService.getOrder(idOrder));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

    @PutMapping("/update")
    public ResponseEntity<Void> updatePrice(@RequestBody ProductoDTO productoDTO){
        log.info("Inicia Actualizando producto...");
        try{
            orderService.updatePriceProduct(productoDTO);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

}
