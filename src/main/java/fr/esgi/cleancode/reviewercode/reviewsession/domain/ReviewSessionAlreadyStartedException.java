package fr.esgi.cleancode.reviewercode.reviewsession.domain;

public class ReviewSessionAlreadyStartedException extends RuntimeException {
  public ReviewSessionAlreadyStartedException(String message) {
    super(message);
  }
}
