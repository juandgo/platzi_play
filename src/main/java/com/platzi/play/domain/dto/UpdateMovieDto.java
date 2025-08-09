package com.platzi.play.domain.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UpdateMovieDto(
        @NotBlank(message = "El titulo no puede estar vacio")
        String title,
        @PastOrPresent(message = "La fecha de estreno tiene que ser en el pasado o presente")
        LocalDate releaseDate,
        @Min(value = 1, message = "El rating debe ser mayor que 0")
        @Max(value = 5, message = "El rating debe ser menor o igual a 5")
        Double rating
) {

}
