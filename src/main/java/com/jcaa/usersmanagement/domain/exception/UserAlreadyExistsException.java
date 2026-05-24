package com.jcaa.usersmanagement.domain.exception;

public final class UserAlreadyExistsException extends DomainException {

  private static final String EMAIL_ALREADY_EXISTS_MSG = "Already exists an user with this email.";

  private UserAlreadyExistsException(final String message) {
    super(message);
  }

  public static UserAlreadyExistsException becauseEmailAlreadyExists() {
    return new UserAlreadyExistsException(EMAIL_ALREADY_EXISTS_MSG);
  }
}
