package fr.esgi.cleancode.reviewercode.reviewsession.domain;

public class CardNotProposedException extends RuntimeException {
  public CardNotProposedException(String message) {
    super(message);
  }
}
