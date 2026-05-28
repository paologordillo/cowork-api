package com.codigo.cowork.service;

import com.codigo.cowork.dto.ReservaRequestDTO;
import com.codigo.cowork.dto.ReservaResponseDTO;
import com.codigo.cowork.mapper.ReservaMapper;
import com.codigo.cowork.model.Reserva;
import com.codigo.cowork.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public ReservaResponseDTO crear(ReservaRequestDTO dto) {
        Reserva reserva = ReservaMapper.toEntity(dto);

        // Regla 6: El estado inicial siempre es PENDIENTE (ignora cualquier entrada externa)
        reserva.setEstado("PENDIENTE");
        reserva.setPasswordInterno("SEGURIDAD_INTERNA_999"); // Campo oculto del R5

        Reserva guardada = reservaRepository.save(reserva);
        return ReservaMapper.toResponse(guardada);
    }

    public Optional<ReservaResponseDTO> obtenerPorId(Long id) {
        return reservaRepository.findById(id).map(ReservaMapper::toResponse);
    }

    public List<ReservaResponseDTO> listarConFiltros(String estado, LocalDate fecha, Long salaId) {
        return reservaRepository.findAll().stream()
                // Regla 10: Combinación de filtros por intersección (evalúa uno tras otro si no son nulos)
                .filter(r -> estado == null || r.getEstado().equalsIgnoreCase(estado))
                .filter(r -> fecha == null || r.getFecha().equals(fecha))
                .filter(r -> salaId == null || r.getSalaId().equals(salaId))
                .map(ReservaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ReservaResponseDTO> listarPorSala(Long salaId) {
        return reservaRepository.findAll().stream()
                .filter(r -> r.getSalaId().equals(salaId))
                .map(ReservaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public Optional<ReservaResponseDTO> cambiarEstado(Long id, String nuevoEstado) {
        // Regla 8: Validación estricta de estados aceptados. Si falla, lanza RuntimeException.
        if (nuevoEstado == null ||
                (!nuevoEstado.equals("PENDIENTE") && !nuevoEstado.equals("CONFIRMADA") && !nuevoEstado.equals("CANCELADA"))) {
            throw new RuntimeException("Estado no permitido: '" + nuevoEstado + "'. Solo se acepta PENDIENTE, CONFIRMADA o CANCELADA.");
        }

        return reservaRepository.findById(id).map(reserva -> {
            reserva.setEstado(nuevoEstado);
            return ReservaMapper.toResponse(reservaRepository.save(reserva));
        });
    }

    public boolean eliminar(Long id) {
        return reservaRepository.deleteById(id);
    }
}
