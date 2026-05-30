package com.jcaa.usersmanagement.domain.model;

import com.jcaa.usersmanagement.domain.exception.MovieDomainException;
import com.jcaa.usersmanagement.domain.valueobject.MovieTitle;
import java.time.LocalDate;
import java.util.Set;
import lombok.Getter;

@Getter
public final class MovieModel {

  private static final int FIRST_MOVIE_YEAR = 1888;
  private static final Set<String> ALLOWED_CLASSIFICATIONS =
      Set.of("Apta todo publico", "+9 anios", "+15 anios", "+18 anios");
  private static final Set<String> ALLOWED_STATUSES =
      Set.of("en_cartelera", "proximamente", "retirada");

  private final String id;
  private final MovieTitle distributionTitle;
  private final MovieTitle originalTitle;
  private final String originalLanguage;
  private final boolean spanishSubtitles;
  private final String originCountries;
  private final int productionYear;
  private final String websiteUrl;
  private final int durationMinutes;
  private final String classification;
  private final LocalDate releaseDate;
  private final String summary;
  private final String status;

  public MovieModel(
      final String id,
      final MovieTitle distributionTitle,
      final MovieTitle originalTitle,
      final String originalLanguage,
      final boolean spanishSubtitles,
      final String originCountries,
      final int productionYear,
      final String websiteUrl,
      final int durationMinutes,
      final String classification,
      final LocalDate releaseDate,
      final String summary,
      final String status) {
    ensureRequired("id", id);
    ensureRequired("originalLanguage", originalLanguage);
    ensureRequired("originCountries", originCountries);
    ensurePositive("durationMinutes", durationMinutes);
    ensureValidProductionYear(productionYear);
    ensureRequired("summary", summary);
    ensureValidClassification(classification);
    ensureValidStatus(status);
    if (releaseDate == null) {
      throw MovieDomainException.becauseFieldIsRequired("releaseDate");
    }

    this.id = id;
    this.distributionTitle = distributionTitle;
    this.originalTitle = originalTitle;
    this.originalLanguage = originalLanguage;
    this.spanishSubtitles = spanishSubtitles;
    this.originCountries = originCountries;
    this.productionYear = productionYear;
    this.websiteUrl = websiteUrl;
    this.durationMinutes = durationMinutes;
    this.classification = classification;
    this.releaseDate = releaseDate;
    this.summary = summary;
    this.status = status;
  }

  private static void ensureRequired(final String fieldName, final String value) {
    if (value == null || value.isBlank()) {
      throw MovieDomainException.becauseFieldIsRequired(fieldName);
    }
  }

  private static void ensurePositive(final String fieldName, final int value) {
    if (value <= 0) {
      throw MovieDomainException.becauseNumberIsInvalid(fieldName);
    }
  }

  private static void ensureValidProductionYear(final int productionYear) {
    final int maxYear = LocalDate.now().getYear() + 2;
    if (productionYear < FIRST_MOVIE_YEAR || productionYear > maxYear) {
      throw MovieDomainException.becauseNumberIsInvalid("productionYear");
    }
  }

  private static void ensureValidClassification(final String classification) {
    ensureRequired("classification", classification);
    if (!ALLOWED_CLASSIFICATIONS.contains(classification)) {
      throw MovieDomainException.becauseClassificationIsInvalid(classification);
    }
  }

  private static void ensureValidStatus(final String status) {
    ensureRequired("status", status);
    if (!ALLOWED_STATUSES.contains(status)) {
      throw MovieDomainException.becauseStatusIsInvalid(status);
    }
  }
}
