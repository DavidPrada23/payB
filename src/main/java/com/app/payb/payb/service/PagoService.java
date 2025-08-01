package com.app.payb.payb.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.app.payb.payb.dto.CheckoutRequestDTO;
import com.app.payb.payb.dto.ConfirmacionPagoDTO;
import com.app.payb.payb.dto.EstadoPagoResponseDTO;
import com.app.payb.payb.dto.ProductoDTO;
import com.app.payb.payb.model.Comercio;
import com.app.payb.payb.model.DetallePago;
import com.app.payb.payb.model.Pago;
import com.app.payb.payb.model.PagoEstado;
import com.app.payb.payb.repository.ComercioRepository;
import com.app.payb.payb.repository.DetallePagoRepository;
import com.app.payb.payb.repository.PagoRepository;

@Service
public class PagoService {
    
    private final PagoRepository pagoRepository;
    private final DetallePagoRepository detallePagoRepository;
    private final ComercioRepository comercioRepository;

    public PagoService(PagoRepository pagoRepository, DetallePagoRepository detallePagoRepository, ComercioRepository comercioRepository){
        this.pagoRepository = pagoRepository;
        this.detallePagoRepository = detallePagoRepository;
        this.comercioRepository = comercioRepository;
    }

    public String crearPago(CheckoutRequestDTO dto){
        Comercio comercio = comercioRepository.findById(dto.getComercioId()).orElseThrow(() -> new RuntimeException("Comercio no existe"));

        String llave = generarLlaveUnica(comercio.getNombre());

        Pago pago = new Pago();
        pago.setComercio(comercio);
        pago.setLlave(llave);
        pago.setEstado(PagoEstado.PENDIENTE);
        pago.setMontoTotal(calcularTotal(dto.getProductos()));

        pago = pagoRepository.save(pago);

        for (ProductoDTO producto : dto.getProductos()){
            DetallePago detalle = new DetallePago();
            detalle.setPago(pago);
            detalle.setNombreProducto(producto.getNombre());
            detalle.setPrecioUnitario(producto.getPrecioUnitario());
            detalle.setCantidad(producto.getCantidad());
            detallePagoRepository.save(detalle);
        }

        return llave;
    }

    public void confirmarPago(ConfirmacionPagoDTO dto){
        Pago pago = pagoRepository.findByLlave(dto.getLlave()).orElseThrow(() -> new RuntimeException("Pago no encontrado"));

        if(!pago.getEstado().equals(PagoEstado.PAGADO)){
            pago.setEstado(PagoEstado.PAGADO);
            pago.setReferenciaBanco(dto.getReferenciaBanco());
            pagoRepository.save(pago);
        }
    }

    public EstadoPagoResponseDTO obtenerEstado(String llave){
        Pago pago = pagoRepository.findByLlave(llave).orElseThrow(() -> new RuntimeException("Pago no encontrado"));

        EstadoPagoResponseDTO dto = new EstadoPagoResponseDTO();
        dto.setLlave(pago.getLlave());
        dto.setEstado(pago.getEstado());
        dto.setReferenciaBanco(pago.getReferenciaBanco());
        return dto;
    }

    private int calcularTotal(List<ProductoDTO> productos){
        return productos.stream().mapToInt(p -> p.getPrecioUnitario() * p.getCantidad()).sum();
    }

    private String generarLlaveUnica(String prefijo){
        return prefijo.toUpperCase().replaceAll("\\s+", "") + "_" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}
