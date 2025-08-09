package com.platzi.play.persistence.mapper;

import com.platzi.play.domain.Genere;
import org.mapstruct.Named;

public class GenereMapper  {

    @Named("stringToGenere")
    public static Genere stringToGenere(String genero){
        if (genero == null) return null;

        return switch (genero.toUpperCase()) {
            case "ACCION" -> Genere.ACTION;
            case "COMEDY" -> Genere.COMEDY;
            case "DRAMA" -> Genere.DRAMA;
            case "ANIMADA" -> Genere.ANIMATED;
            case "TERROR" -> Genere.HORROR;
            case "CIENCIA_FICCION" -> Genere.SCI_FI;
            default -> throw new IllegalArgumentException("Unknown genre: " + genero);
        };
    }

    @Named("genereToString")
    public static String genereToString(Genere genere) {
        if (genere == null) return null;

        return switch (genere) {
            case ACTION -> "ACCION";
            case COMEDY -> "COMEDY";
            case DRAMA -> "DRAMA";
            case ANIMATED -> "ANIMADA";
            case HORROR -> "TERROR";
            case SCI_FI -> "CIENCIA_FICCION";
        };
    }


}
