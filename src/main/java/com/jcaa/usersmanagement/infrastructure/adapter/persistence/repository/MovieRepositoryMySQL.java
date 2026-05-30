package com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository;

import com.jcaa.usersmanagement.application.movie.MovieContracts.DeleteMoviePort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetAllMoviesPort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.GetMovieByIdPort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.SaveMoviePort;
import com.jcaa.usersmanagement.application.movie.MovieContracts.UpdateMoviePort;
import com.jcaa.usersmanagement.domain.exception.MovieDomainException;
import com.jcaa.usersmanagement.domain.model.MovieModel;
import com.jcaa.usersmanagement.domain.valueobject.MovieTitle;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class MovieRepositoryMySQL
    implements SaveMoviePort, UpdateMoviePort, DeleteMoviePort, GetMovieByIdPort, GetAllMoviesPort {

  private static final String SELECT_COLUMNS =
      "id, distribution_title, original_title, original_language, spanish_subtitles, "
          + "origin_countries, production_year, website_url, duration_minutes, classification, "
          + "release_date, summary, status";

  private static final String SQL_INSERT =
      "INSERT INTO movies ("
          + SELECT_COLUMNS
          + ", created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), NOW())";

  private static final String SQL_UPDATE =
      "UPDATE movies SET distribution_title = ?, original_title = ?, original_language = ?, "
          + "spanish_subtitles = ?, origin_countries = ?, production_year = ?, website_url = ?, "
          + "duration_minutes = ?, classification = ?, release_date = ?, summary = ?, "
          + "status = ?, updated_at = NOW() WHERE id = ?";

  private static final String SQL_SELECT_BY_ID =
      "SELECT " + SELECT_COLUMNS + " FROM movies WHERE id = ? LIMIT 1";

  private static final String SQL_SELECT_ALL =
      "SELECT " + SELECT_COLUMNS + " FROM movies ORDER BY distribution_title ASC";

  private static final String SQL_DELETE = "DELETE FROM movies WHERE id = ?";

  private final Connection connection;

  @Override
  public MovieModel save(final MovieModel movie) {
    try (PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
      fillInsert(statement, movie);
      statement.executeUpdate();
      return findByIdOrFail(movie.getId());
    } catch (SQLException exception) {
      throw PersistenceException.becauseSaveFailed(movie.getId(), exception);
    }
  }

  @Override
  public MovieModel update(final MovieModel movie) {
    try (PreparedStatement statement = connection.prepareStatement(SQL_UPDATE)) {
      fillUpdate(statement, movie);
      statement.executeUpdate();
      return findByIdOrFail(movie.getId());
    } catch (SQLException exception) {
      throw PersistenceException.becauseUpdateFailed(movie.getId(), exception);
    }
  }

  @Override
  public void delete(final String id) {
    try (PreparedStatement statement = connection.prepareStatement(SQL_DELETE)) {
      statement.setString(1, id);
      statement.executeUpdate();
    } catch (SQLException exception) {
      throw PersistenceException.becauseDeleteFailed(id, exception);
    }
  }

  @Override
  public Optional<MovieModel> getById(final String id) {
    try (PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_ID)) {
      statement.setString(1, id);
      ResultSet resultSet = statement.executeQuery();
      if (!resultSet.next()) {
        return Optional.empty();
      }
      return Optional.of(fromResultSet(resultSet));
    } catch (SQLException exception) {
      throw PersistenceException.becauseFindByIdFailed(id, exception);
    }
  }

  @Override
  public List<MovieModel> getAll() {
    try (PreparedStatement statement = connection.prepareStatement(SQL_SELECT_ALL)) {
      ResultSet resultSet = statement.executeQuery();
      List<MovieModel> movies = new ArrayList<>();
      while (resultSet.next()) {
        movies.add(fromResultSet(resultSet));
      }
      return movies;
    } catch (SQLException exception) {
      throw PersistenceException.becauseFindAllFailed(exception);
    }
  }

  private MovieModel findByIdOrFail(final String id) {
    return getById(id).orElseThrow(() -> MovieDomainException.becauseMovieWasNotFound(id));
  }

  private static void fillInsert(final PreparedStatement statement, final MovieModel movie)
      throws SQLException {
    statement.setString(1, movie.getId());
    statement.setString(2, movie.getDistributionTitle().value());
    statement.setString(3, movie.getOriginalTitle().value());
    statement.setString(4, movie.getOriginalLanguage());
    statement.setBoolean(5, movie.isSpanishSubtitles());
    statement.setString(6, movie.getOriginCountries());
    statement.setInt(7, movie.getProductionYear());
    statement.setString(8, movie.getWebsiteUrl());
    statement.setInt(9, movie.getDurationMinutes());
    statement.setString(10, movie.getClassification());
    statement.setDate(11, Date.valueOf(movie.getReleaseDate()));
    statement.setString(12, movie.getSummary());
    statement.setString(13, movie.getStatus());
  }

  private static void fillUpdate(final PreparedStatement statement, final MovieModel movie)
      throws SQLException {
    statement.setString(1, movie.getDistributionTitle().value());
    statement.setString(2, movie.getOriginalTitle().value());
    statement.setString(3, movie.getOriginalLanguage());
    statement.setBoolean(4, movie.isSpanishSubtitles());
    statement.setString(5, movie.getOriginCountries());
    statement.setInt(6, movie.getProductionYear());
    statement.setString(7, movie.getWebsiteUrl());
    statement.setInt(8, movie.getDurationMinutes());
    statement.setString(9, movie.getClassification());
    statement.setDate(10, Date.valueOf(movie.getReleaseDate()));
    statement.setString(11, movie.getSummary());
    statement.setString(12, movie.getStatus());
    statement.setString(13, movie.getId());
  }

  private static MovieModel fromResultSet(final ResultSet resultSet) throws SQLException {
    return new MovieModel(
        resultSet.getString("id"),
        new MovieTitle(resultSet.getString("distribution_title")),
        new MovieTitle(resultSet.getString("original_title")),
        resultSet.getString("original_language"),
        resultSet.getBoolean("spanish_subtitles"),
        resultSet.getString("origin_countries"),
        resultSet.getInt("production_year"),
        resultSet.getString("website_url"),
        resultSet.getInt("duration_minutes"),
        resultSet.getString("classification"),
        resultSet.getDate("release_date").toLocalDate(),
        resultSet.getString("summary"),
        resultSet.getString("status"));
  }
}
