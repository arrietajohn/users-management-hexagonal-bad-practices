package com.jcaa.usersmanagement.domain.valueobject;

import com.jcaa.usersmanagement.domain.exception.MovieDomainException;

public record MovieTitle(String value) {

  private static final int MAX_LENGTH = 200;

  public MovieTitle {
    if (value == null || value.isBlank()) {
      throw MovieDomainException.becauseMovieTitleIsRequired();
    }
    if (value.length() > MAX_LENGTH) {
      throw MovieDomainException.becauseMovieTitleIsTooLong(MAX_LENGTH);
    }
  }
}
