package com.codigo.cowork.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaResponseDTO(
        Long id,
        Long salaId,
        String responsable,
        String email,

        @JsonFormat(pattern = "yyyy-MM-dd") // Patrón de fecha requerido
        LocalDate fecha,

        @JsonFormat(pattern = "HH:mm") // Patrón de hora requerido
        LocalTime horaInicio,

        @JsonFormat(pattern = "HH:mm") // Patrón de hora requerido
        LocalTime horaFin,

        String estado
) {}
