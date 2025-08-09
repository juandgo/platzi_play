package com.platzi.play.domain.dto;

import com.platzi.play.domain.Genere;

import java.time.LocalDate;

public record MovieDto(
        Long id,
        String title,
        Integer duration,
        Genere genere,
        LocalDate releaseDate,
        Double rating
) {

}
