package fr.esgi.cleancode.reviewercode.fixtures;

import java.time.LocalDate;

public class FixedDateProvider implements DateProvider {

    private LocalDate today;

    public FixedDateProvider(LocalDate today) {
        this.today = today;
    }

    public void moveTo(LocalDate date) {
        this.today = date;
    }

    @Override
    public LocalDate today() {
        return today;
    }
}
