package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.application.CreateCard;
import fr.esgi.cleancode.reviewercode.card.application.ListCards;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {

    private final CreateCard createCard;
    private final ListCards listCards;

    public CardController(CreateCard createCard, ListCards listCards) {
        this.createCard = createCard;
        this.listCards = listCards;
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
}

