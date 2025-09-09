package com.uros.bioskop.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MovieResponseDTO {
    private Long id;
    private String name;
    private int duration;
    private String posterUrl;
    private String director;
    private List<String> genres;
    private List<String> actors;
    public MovieResponseDTO(Long id, String name, int duration, String posterUrl, String director, List<String> genres, List<String> actors) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.posterUrl = posterUrl;
        this.director = director;
        this.genres = genres;
        this.actors = actors;
    }

}
