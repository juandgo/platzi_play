package com.platzi.play.domain.exception;

public class MovieAlreadyExitsException extends RuntimeException {

    public MovieAlreadyExitsException(String movieTitle) {
        super("La pelicula "+movieTitle+" ya existe.");
    }



}
