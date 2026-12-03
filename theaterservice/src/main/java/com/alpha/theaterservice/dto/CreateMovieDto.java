
package com.alpha.theaterservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CreateMovieDto {	

    @NotBlank(message = "Movie title is required")
    private String title;

    @NotBlank(message = "Movie description is required")
    private String description;

    @NotBlank(message = "Movie cast is required")
    private String moviecast;

    @Positive(message = "Movie duration must be greater than 0")
    private double duration;

    @NotBlank(message = "Movie languages is required")
    private String language;

    public CreateMovieDto() {
        super();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMoviecast() {
        return moviecast;
    }

    public void setMoviecast(String moviecast) {
        this.moviecast = moviecast;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
	