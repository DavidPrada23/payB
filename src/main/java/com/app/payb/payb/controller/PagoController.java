package com.app.payb.payb.controller;

import org.springframework.web.bind.annotation.RestController;

import com.app.payb.payb.dto.CheckoutRequestDTO;
import com.app.payb.payb.dto.ConfirmacionPagoDTO;
import com.app.payb.payb.dto.EstadoPagoResponseDTO;
import com.app.payb.payb.service.PagoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/pago")
@CrossOrigin // para permmitir llamadas desde el frontend en React
public class PagoController {
    
    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    // POST /api/pago/checkout
    @PostMapping("/checkout")
    public ResponseEntity<String> crearPago(@RequestBody CheckoutRequestDTO resquest) {
        String llave = pagoService.crearPago(resquest);
        
        return ResponseEntity.ok(llave);
    }

    // POST /api/pago/confirmar
    @PostMapping("/confirmar")
    public ResponseEntity<String> confirmarPago(@RequestBody ConfirmacionPagoDTO dto) {
        pagoService.confirmarPago(dto);
    
        return ResponseEntity.ok("Pago confirmado correctamente.");
    }

    // GET /api/pago/estado/{llave}
    @GetMapping("/estado/{llave}")
    public ResponseEntity<EstadoPagoResponseDTO> consultarEstado(@PathVariable String llave) {
        EstadoPagoResponseDTO estado = pagoService.obtenerEstado(llave);
        return ResponseEntity.ok(estado);
    }
    
    
}
