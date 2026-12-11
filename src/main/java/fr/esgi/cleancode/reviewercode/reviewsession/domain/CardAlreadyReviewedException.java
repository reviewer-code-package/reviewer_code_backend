package fr.esgi.cleancode.reviewercode.reviewsession.domain;

public class CardAlreadyReviewedException extends RuntimeException {
  public CardAlreadyReviewedException(String message) {
    super(message);
  }
}
