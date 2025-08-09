package com.platzi.play.web.controller;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.SuggestRequestDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.domain.service.MovieService;
import com.platzi.play.domain.service.PlatziPlayAiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations related to movies of Platzi Play")
public class MovieController {

    //no se usa por que ya realicé la separación de responsabilidades
//    private final CrudMovieEntity crudMovieEntity;

//    public MovieController(CrudMovieEntity crudMovieEntity) {
//        this.crudMovieEntity = crudMovieEntity;
//    }

    private final MovieService movieService;
    private final PlatziPlayAiService aiService;

    public MovieController(MovieService movieService, PlatziPlayAiService aiService) {
        this.movieService = movieService;
        this.aiService = aiService;
    }

    @GetMapping
    public ResponseEntity<List<MovieDto>> getAll(){
        return ResponseEntity.ok(this.movieService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a movie by its id",
            description = "Provide an id to look up specific movie from Platzi Play",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Found the movie"),
                    @ApiResponse(responseCode = "404", description = "Movie not found", content=@Content)
            }
    )
    public ResponseEntity<MovieDto> getById(@Parameter(description = "Identificador de la película a obtener", example = "9") @PathVariable long id) {
        MovieDto movie = this.movieService.getById(id);
        if(movie != null){
            return ResponseEntity.ok(movie);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/suggest")
    public ResponseEntity<String> generateMoviesSuggestion(@RequestBody SuggestRequestDto suggestRequestDto) {
        // Validar que el valor no sea null o vacío
        if (suggestRequestDto.userPreference() == null || suggestRequestDto.userPreference().isBlank()) {
            return ResponseEntity.badRequest().body("userPreference must not be null or blank");
        }
        return ResponseEntity.ok(this.aiService.generateMoviesSuggestion(suggestRequestDto.userPreference()));
    }

    @PostMapping
    public ResponseEntity<MovieDto> add(@RequestBody MovieDto movieDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.movieService.add(movieDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> update(@PathVariable long id, @RequestBody @Valid UpdateMovieDto updateMovieDto){
        return ResponseEntity.ok(this.movieService.update(id, updateMovieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        MovieDto movie = this.movieService.getById(id);
        if (movie != null) {
            // Assuming there's a delete method in the service
            this.movieService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
