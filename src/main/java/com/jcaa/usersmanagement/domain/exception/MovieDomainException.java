package com.jcaa.usersmanagement.domain.exception;

public final class MovieDomainException extends DomainException {

  private MovieDomainException(final String message) {
    super(message);
  }

  public static MovieDomainException becauseMovieTitleIsRequired() {
    return new MovieDomainException("Movie title is required.");
  }

  public static MovieDomainException becauseMovieTitleIsTooLong(final int maxLength) {
    return new MovieDomainException("Movie title must have at most " + maxLength + " characters.");
  }

  public static MovieDomainException becauseMovieWasNotFound(final String id) {
    return new MovieDomainException("Movie with ID '" + id + "' was not found.");
  }

  public static MovieDomainException becauseFieldIsRequired(final String fieldName) {
    return new MovieDomainException("Movie field '" + fieldName + "' is required.");
  }

  public static MovieDomainException becauseNumberIsInvalid(final String fieldName) {
    return new MovieDomainException("Movie field '" + fieldName + "' has an invalid value.");
  }

  public static MovieDomainException becauseClassificationIsInvalid(final String classification) {
    return new MovieDomainException("Movie classification '" + classification + "' is not allowed.");
  }

  public static MovieDomainException becauseStatusIsInvalid(final String status) {
    return new MovieDomainException("Movie status '" + status + "' is not allowed.");
  }
}
