package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller;

import com.jcaa.usersmanagement.application.movie.MovieContracts.CreateMovieCommand;
import com.jcaa.usersmanagement.application.movie.MovieContracts.CreateMovieUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.DeleteMovieCommand;
import com.jcaa.usersmanagement.application.movie.MovieContracts.DeleteMovieUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetAllMoviesUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetMovieByIdQuery;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetMovieByIdUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.UpdateMovieCommand;
import com.jcaa.usersmanagement.application.movie.MovieContracts.UpdateMovieUseCase;
import com.jcaa.usersmanagement.domain.model.MovieModel;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class MovieController {

  private final CreateMovieUseCase createMovieUseCase;
  private final UpdateMovieUseCase updateMovieUseCase;
  private final DeleteMovieUseCase deleteMovieUseCase;
  private final GetMovieByIdUseCase getMovieByIdUseCase;
  private final GetAllMoviesUseCase getAllMoviesUseCase;

  public MovieResponse createMovie(final MovieRequest request) {
    return toResponse(createMovieUseCase.execute(toCreateCommand(request)));
  }

  public MovieResponse updateMovie(final MovieRequest request) {
    return toResponse(updateMovieUseCase.execute(toUpdateCommand(request)));
  }

  public void deleteMovie(final String id) {
    deleteMovieUseCase.execute(new DeleteMovieCommand(id));
  }

  public MovieResponse findMovieById(final String id) {
    return toResponse(getMovieByIdUseCase.execute(new GetMovieByIdQuery(id)));
  }

  public List<MovieResponse> listMovies() {
    return getAllMoviesUseCase.execute().stream().map(MovieController::toResponse).toList();
  }

  private static CreateMovieCommand toCreateCommand(final MovieRequest request) {
    return new CreateMovieCommand(
        request.id(),
        request.distributionTitle(),
        request.originalTitle(),
        request.originalLanguage(),
        request.spanishSubtitles(),
        request.originCountries(),
        request.productionYear(),
        blankToNull(request.websiteUrl()),
        request.durationMinutes(),
        request.classification(),
        request.releaseDate(),
        request.summary(),
        request.status());
  }

  private static UpdateMovieCommand toUpdateCommand(final MovieRequest request) {
    return new UpdateMovieCommand(
        request.id(),
        request.distributionTitle(),
        request.originalTitle(),
        request.originalLanguage(),
        request.spanishSubtitles(),
        request.originCountries(),
        request.productionYear(),
        blankToNull(request.websiteUrl()),
        request.durationMinutes(),
        request.classification(),
        request.releaseDate(),
        request.summary(),
        request.status());
  }

  private static MovieResponse toResponse(final MovieModel movie) {
    return new MovieResponse(
        movie.getId(),
        movie.getDistributionTitle().value(),
        movie.getOriginalTitle().value(),
        movie.getOriginalLanguage(),
        movie.isSpanishSubtitles(),
        movie.getOriginCountries(),
        movie.getProductionYear(),
        movie.getWebsiteUrl(),
        movie.getDurationMinutes(),
        movie.getClassification(),
        movie.getReleaseDate(),
        movie.getSummary(),
        movie.getStatus());
  }

  private static String blankToNull(final String value) {
    return value == null || value.isBlank() ? null : value;
  }

  public record MovieRequest(
      String id,
      String distributionTitle,
      String originalTitle,
      String originalLanguage,
      boolean spanishSubtitles,
      String originCountries,
      int productionYear,
      String websiteUrl,
      int durationMinutes,
      String classification,
      LocalDate releaseDate,
      String summary,
      String status) {
  }

  public record MovieResponse(
      String id,
      String distributionTitle,
      String originalTitle,
      String originalLanguage,
      boolean spanishSubtitles,
      String originCountries,
      int productionYear,
      String websiteUrl,
      int durationMinutes,
      String classification,
      LocalDate releaseDate,
      String summary,
      String status) {
  }
}
