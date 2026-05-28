package com.codigo.cowork.service;

import com.codigo.cowork.dto.SalaRequestDTO;
import com.codigo.cowork.dto.SalaResponseDTO;
import com.codigo.cowork.mapper.SalaMapper;
import com.codigo.cowork.model.Sala;
import com.codigo.cowork.repository.ReservaRepository;
import com.codigo.cowork.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SalaService {

    private final SalaRepository salaRepository;
    private final ReservaRepository reservaRepository;

    // Inyección por constructor
    public SalaService(SalaRepository salaRepository, ReservaRepository reservaRepository) {
        this.salaRepository = salaRepository;
        this.reservaRepository = reservaRepository;
    }

    public List<SalaResponseDTO> listarTodas() {
        return salaRepository.findAll().stream()
                .map(SalaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public Optional<SalaResponseDTO> obtenerPorId(Long id) {
        return salaRepository.findById(id).map(SalaMapper::toResponse);
    }

    public SalaResponseDTO crear(SalaRequestDTO dto) {
        Sala sala = SalaMapper.toEntity(dto);
        Sala guardada = salaRepository.save(sala);
        return SalaMapper.toResponse(guardada);
    }

    public Optional<SalaResponseDTO> actualizar(Long id, SalaRequestDTO dto) {
        return salaRepository.findById(id).map(existente -> {
            existente.setCodigo(dto.codigo());
            existente.setNombre(dto.nombre());
            existente.setCapacidad(dto.capacidad());
            existente.setUbicacion(dto.ubicacion());
            if (dto.activa() != null) {
                existente.setActiva(dto.activa());
            }
            return SalaMapper.toResponse(salaRepository.save(existente));
        });
    }

    public boolean eliminar(Long id) {
        if (salaRepository.findById(id).isPresent()) {
            reservaRepository.deleteBySalaId(id);
            return salaRepository.deleteById(id);
        }
        return false;
    }
}
