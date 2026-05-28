package com.codigo.cowork.repository;

import com.codigo.cowork.model.Reserva;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ReservaRepository {
    private final List<Reserva> reservas = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Reserva> findAll() {
        return new ArrayList<>(reservas);
    }

    public Optional<Reserva> findById(Long id) {
        return reservas.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public Reserva save(Reserva reserva) {
        if (reserva.getId() == null) {
            reserva.setId(idGenerator.getAndIncrement());
            reservas.add(reserva);
            return reserva;
        } else {
            return findById(reserva.getId()).map(existente -> {
                existente.setEstado(reserva.getEstado());
                return existente;
            }).orElseGet(() -> {
                reservas.add(reserva);
                return reserva;
            });
        }
    }

    public boolean deleteById(Long id) {
        return reservas.removeIf(r -> r.getId().equals(id));
    }

    public void deleteBySalaId(Long salaId) {
        reservas.removeIf(r -> r.getSalaId().equals(salaId));
    }
}
