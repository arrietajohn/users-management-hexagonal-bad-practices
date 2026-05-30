package com.jcaa.usersmanagement.application.movie;

import com.jcaa.usersmanagement.domain.model.MovieModel;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public final class MovieContracts {

  private MovieContracts() {
  }

  public record CreateMovieCommand(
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

  public record UpdateMovieCommand(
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

  public record DeleteMovieCommand(String id) {
  }

  public record GetMovieByIdQuery(String id) {
  }

  public interface CreateMovieUseCase {
    MovieModel execute(CreateMovieCommand command);
  }

  public interface UpdateMovieUseCase {
    MovieModel execute(UpdateMovieCommand command);
  }

  public interface DeleteMovieUseCase {
    void execute(DeleteMovieCommand command);
  }

  public interface GetMovieByIdUseCase {
    MovieModel execute(GetMovieByIdQuery query);
  }

  public interface GetAllMoviesUseCase {
    List<MovieModel> execute();
  }

  public interface SaveMoviePort {
    MovieModel save(MovieModel movie);
  }

  public interface UpdateMoviePort {
    MovieModel update(MovieModel movie);
  }

  public interface DeleteMoviePort {
    void delete(String id);
  }

  public interface GetMovieByIdPort {
    Optional<MovieModel> getById(String id);
  }

  public interface GetAllMoviesPort {
    List<MovieModel> getAll();
  }
}
