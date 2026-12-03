package com.alpha.theaterservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateShowDto {
	@NotBlank(message = "Movie title is required")
	private String title;
	@NotBlank(message = "Description is required")
	private String description;

	@NotNull(message = "Show date is required")
	private LocalDate date;

	@NotNull(message = "Show time is required")
	private LocalTime time;
	@NotBlank(message = "Language is required")
	private String language;

	@Positive(message = "Duration must be greater than 0")
	private double duration;

	@Positive(message = "Screen number must be greater than 0")
	private int screenno;
	@NotNull(message = "Movie ID is required")
	@Positive(message = "Movie ID must be greater than 0")
	private Long movieId;

	@NotNull(message = "Price is required")
	@Positive(message = "Price must be greater than 0")
	private Double price;
	@Positive(message = "Capacity must be greater than 0")
	private int capacity;

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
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

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getTime() {
		return time;
	}

	public void setTime(LocalTime time) {
		this.time = time;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public int getScreenno() {
		return screenno;
	}

	public void setScreenno(int screenno) {
		this.screenno = screenno;
	}

	public long getMovieId() {
		return movieId;
	}

	public void setMovieId(long movieId) {
		this.movieId = movieId;
	}

}
