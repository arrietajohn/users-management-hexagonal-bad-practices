package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.MovieController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.MovieController.MovieRequest;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.MovieController.MovieResponse;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class MovieHandler implements OperationHandler {

  public enum Action {
    LIST,
    FIND,
    CREATE,
    UPDATE,
    DELETE
  }

  private final MovieController movieController;
  private final ConsoleIO console;
  private final Action action;

  @Override
  public void handle() {
    switch (action) {
      case LIST -> listMovies();
      case FIND -> findMovie();
      case CREATE -> createMovie();
      case UPDATE -> updateMovie();
      case DELETE -> deleteMovie();
    }
  }

  private void listMovies() {
    final var movies = movieController.listMovies();
    if (movies.isEmpty()) {
      console.println("  No movies registered.");
      return;
    }
    movies.forEach(this::printMovie);
  }

  private void findMovie() {
    printMovie(movieController.findMovieById(readId()));
  }

  private void createMovie() {
    printMovie(movieController.createMovie(readMovie()));
    console.println("  Movie created successfully.");
  }

  private void updateMovie() {
    printMovie(movieController.updateMovie(readMovie()));
    console.println("  Movie updated successfully.");
  }

  private void deleteMovie() {
    movieController.deleteMovie(readId());
    console.println("  Movie deleted successfully.");
  }

  private String readId() {
    return console.readRequired("Movie ID: ");
  }

  private MovieRequest readMovie() {
    final String id = readId();
    final String distributionTitle = console.readRequired("Distribution title: ");
    final String originalTitle = console.readRequired("Original title: ");
    final String originalLanguage = console.readRequired("Original language: ");
    final boolean spanishSubtitles = readBoolean("Spanish subtitles (true/false): ");
    final String originCountries = console.readRequired("Origin countries: ");
    final int productionYear = console.readInt("Production year: ");
    final String websiteUrl = console.readOptional("Website URL (optional): ");
    final int durationMinutes = console.readInt("Duration minutes: ");
    final String classification =
        console.readRequired("Classification (Apta todo publico / +9 anios / +15 anios / +18 anios): ");
    final LocalDate releaseDate = LocalDate.parse(console.readRequired("Release date (YYYY-MM-DD): "));
    final String summary = console.readRequired("Summary: ");
    final String status = console.readRequired("Status (en_cartelera / proximamente / retirada): ");
    return new MovieRequest(
        id,
        distributionTitle,
        originalTitle,
        originalLanguage,
        spanishSubtitles,
        originCountries,
        productionYear,
        websiteUrl,
        durationMinutes,
        classification,
        releaseDate,
        summary,
        status);
  }

  private boolean readBoolean(final String prompt) {
    return Boolean.parseBoolean(console.readRequired(prompt));
  }

  private void printMovie(final MovieResponse movie) {
    console.println();
    console.println("  ID                  : " + movie.id());
    console.println("  Distribution title  : " + movie.distributionTitle());
    console.println("  Original title      : " + movie.originalTitle());
    console.println("  Original language   : " + movie.originalLanguage());
    console.println("  Spanish subtitles   : " + movie.spanishSubtitles());
    console.println("  Origin countries    : " + movie.originCountries());
    console.println("  Production year     : " + movie.productionYear());
    console.println("  Website URL         : " + movie.websiteUrl());
    console.println("  Duration minutes    : " + movie.durationMinutes());
    console.println("  Classification      : " + movie.classification());
    console.println("  Release date        : " + movie.releaseDate());
    console.println("  Summary             : " + movie.summary());
    console.println("  Status              : " + movie.status());
  }
}
