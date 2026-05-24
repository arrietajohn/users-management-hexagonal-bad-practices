package com.jcaa.usersmanagement.domain.model;

import java.util.Objects;
import lombok.Value;

@Value
public class EmailDestinationModel {

  private static final String DESTINATION_EMAIL_REQUIRED = "El email del destinatario es requerido.";
  private static final String DESTINATION_NAME_REQUIRED  = "El nombre del destinatario es requerido.";
  private static final String SUBJECT_REQUIRED           = "El asunto es requerido.";
  private static final String BODY_REQUIRED              = "El cuerpo del mensaje es requerido.";

  String destinationEmail;
  String destinationName;
  String subject;
  String body;

  public EmailDestinationModel(
      final String destinationEmail,
      final String destinationName,
      final String subject,
      final String body) {
    this.destinationEmail = validateNotBlank(destinationEmail, DESTINATION_EMAIL_REQUIRED);
    this.destinationName  = validateNotBlank(destinationName,  DESTINATION_NAME_REQUIRED);
    this.subject          = validateNotBlank(subject,          SUBJECT_REQUIRED);
    this.body             = validateNotBlank(body,             BODY_REQUIRED);
  }

  private static String validateNotBlank(final String value, final String errorMessage) {
    Objects.requireNonNull(value, errorMessage);
    if (value.trim().isEmpty()) {
      throw new IllegalArgumentException(errorMessage);
    }
    return value;
  }
}
