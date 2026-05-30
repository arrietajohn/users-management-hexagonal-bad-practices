package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.movie.MovieContracts.CreateMovieCommand;
import com.jcaa.usersmanagement.application.movie.MovieContracts.CreateMovieUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.DeleteMovieCommand;
import com.jcaa.usersmanagement.application.movie.MovieContracts.DeleteMoviePort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.DeleteMovieUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetAllMoviesPort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetAllMoviesUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetMovieByIdPort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetMovieByIdQuery;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetMovieByIdUseCase;
import com.jcaa.usersmanagement.application.movie.MovieContracts.SaveMoviePort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.UpdateMovieCommand;
import com.jcaa.usersmanagement.application.movie.MovieContracts.UpdateMoviePort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.UpdateMovieUseCase;
import com.jcaa.usersmanagement.domain.exception.MovieDomainException;
import com.jcaa.usersmanagement.domain.model.MovieModel;
import com.jcaa.usersmanagement.domain.valueobject.MovieTitle;
import java.util.List;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class MovieCrudService
    implements CreateMovieUseCase,
        UpdateMovieUseCase,
        DeleteMovieUseCase,
        GetMovieByIdUseCase,
        GetAllMoviesUseCase {

  private final SaveMoviePort saveMoviePort;
  private final UpdateMoviePort updateMoviePort;
  private final DeleteMoviePort deleteMoviePort;
  private final GetMovieByIdPort getMovieByIdPort;
  private final GetAllMoviesPort getAllMoviesPort;

  @Override
  public MovieModel execute(final CreateMovieCommand command) {
    return saveMoviePort.save(fromCreateCommand(command));
  }

  @Override
  public MovieModel execute(final UpdateMovieCommand command) {
    ensureMovieExists(command.id());
    return updateMoviePort.update(fromUpdateCommand(command));
  }

  @Override
  public void execute(final DeleteMovieCommand command) {
    ensureMovieExists(command.id());
    deleteMoviePort.delete(command.id());
  }

  @Override
  public MovieModel execute(final GetMovieByIdQuery query) {
    return getMovieByIdPort
        .getById(query.id())
        .orElseThrow(() -> MovieDomainException.becauseMovieWasNotFound(query.id()));
  }

  @Override
  public List<MovieModel> execute() {
    return getAllMoviesPort.getAll();
  }

  private void ensureMovieExists(final String id) {
    if (getMovieByIdPort.getById(id).isEmpty()) {
      throw MovieDomainException.becauseMovieWasNotFound(id);
    }
  }

  private static MovieModel fromCreateCommand(final CreateMovieCommand command) {
    return new MovieModel(
        command.id(),
        new MovieTitle(command.distributionTitle()),
        new MovieTitle(command.originalTitle()),
        command.originalLanguage(),
        command.spanishSubtitles(),
        command.originCountries(),
        command.productionYear(),
        command.websiteUrl(),
        command.durationMinutes(),
        command.classification(),
        command.releaseDate(),
        command.summary(),
        command.status());
  }

  private static MovieModel fromUpdateCommand(final UpdateMovieCommand command) {
    return new MovieModel(
        command.id(),
        new MovieTitle(command.distributionTitle()),
        new MovieTitle(command.originalTitle()),
        command.originalLanguage(),
        command.spanishSubtitles(),
        command.originCountries(),
        command.productionYear(),
        command.websiteUrl(),
        command.durationMinutes(),
        command.classification(),
        command.releaseDate(),
        command.summary(),
        command.status());
  }
}
