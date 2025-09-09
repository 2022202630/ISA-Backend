package com.uros.bioskop.dtos;

import lombok.Getter;
import lombok.Setter;
import java.util.List;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class MovieRequest {
    private String name;
    private Integer duration;
    private String directorName;
    private List<String> genreNames;
    private List<String> actorNames;
}
