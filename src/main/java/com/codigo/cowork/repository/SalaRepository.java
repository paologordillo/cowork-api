package com.codigo.cowork.repository;

import com.codigo.cowork.model.Sala;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class SalaRepository {

    private final List<Sala> salas = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Sala> findAll() {
        return new ArrayList<>(salas);
    }

    public Optional<Sala> findById(Long id) {
        return salas.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public Sala save(Sala sala) {
        if (sala.getId() == null) {
            sala.setId(idGenerator.getAndIncrement());
            salas.add(sala);
            return sala;
        } else {
            return findById(sala.getId()).map(existente -> {
                existente.setCodigo(sala.getCodigo());
                existente.setNombre(sala.getNombre());
                existente.setCapacidad(sala.getCapacidad());
                existente.setUbicacion(sala.getUbicacion());
                existente.setActiva(sala.isActiva());
                return existente;
            }).orElseGet(() -> {
                salas.add(sala);
                return sala;
            });
        }
    }

    public boolean deleteById(Long id) {
        return salas.removeIf(s -> s.getId().equals(id));
    }
}
