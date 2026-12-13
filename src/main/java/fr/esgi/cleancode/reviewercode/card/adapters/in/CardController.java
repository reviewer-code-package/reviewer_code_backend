package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.application.CreateCard;
import fr.esgi.cleancode.reviewercode.card.application.ListCards;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import fr.esgi.cleancode.reviewercode.card.application.ReviewCard;
import fr.esgi.cleancode.reviewercode.card.domain.CardId;
import org.springframework.web.bind.annotation.PatchMapping;
import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {

    private final CreateCard createCard;
    private final ListCards listCards;
    private final ReviewCard reviewCard;

    public CardController(CreateCard createCard, ListCards listCards, ReviewCard reviewCard) {
        this.createCard = createCard;
        this.listCards = listCards;
        this.reviewCard = reviewCard;
    }

    @GetMapping
    public List<CardResponse> getCards(@RequestParam(required = false) List<String> tags) {
        return listCards.handle(tags).stream()
                .map(CardResponse::from)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse createCard(@RequestBody CardRequest request) {
        return CardResponse.from(createCard.handle(request.toCommand()));
    }
    
    @PatchMapping("/{cardId}/review")
    public ReviewOutcomeResponse reviewCard(
            @PathVariable String cardId,
            @RequestBody ReviewRequest request) {

        return ReviewOutcomeResponse.from(
                reviewCard.handle(
                        CardId.parse(cardId),
                        request.toMeasuredValue(),
                        request.toWaiver()));
    }
}

