package fr.esgi.cleancode.reviewercode.card.domain;

import fr.esgi.cleancode.reviewercode.evaluation.domain.Conformity;
import fr.esgi.cleancode.reviewercode.evaluation.domain.Evaluation;
import fr.esgi.cleancode.reviewercode.metric.domain.MeasuredValue;
import fr.esgi.cleancode.reviewercode.metric.domain.Metric;
import fr.esgi.cleancode.reviewercode.metric.domain.Threshold;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;

import java.time.LocalDate;
import java.util.*;

public final class Card {

    private final CardId id;
    private final UserId owner;
    private final ModulePath module;
    private final Metric metric;
    private final Threshold threshold;
    private final Set<Tag> tags;
    private final Level level;
    private final LocalDate lastReviewDate;

    private Card(Builder builder) {
        this.id = Objects.requireNonNull(builder.id);
        this.owner = Objects.requireNonNull(builder.owner);
        this.module = Objects.requireNonNull(builder.module);
        this.metric = Objects.requireNonNull(builder.metric);
        this.threshold = Objects.requireNonNull(builder.threshold);
        this.tags = Collections.unmodifiableSet(new LinkedHashSet<>(builder.tags));
        this.level = Objects.requireNonNull(builder.level);
        this.lastReviewDate = builder.lastReviewDate;
    }

    public static Card create(UserId owner, ModulePath module, Metric metric, Threshold threshold, Set<Tag> tags) {
        Builder builder = new Builder();
        builder.id = CardId.generate();
        builder.owner = owner;
        builder.module = module;
        builder.metric = metric;
        builder.threshold = threshold;
        builder.tags = tags;
        builder.level = Level.initial();
        return new Card(builder);
    }

    public CardReview review(MeasuredValue measure, Waiver waiver, LocalDate reviewDate) {
        Evaluation evaluation = evaluate(measure);
        boolean waived = waiver == Waiver.FORCE_CONFORMITY && !evaluation.isConform();
        Conformity retainedConformity = waived ? Conformity.CONFORM : evaluation.conformity();

        Builder reviewed = toBuilder();
        reviewed.level = level.after(retainedConformity);
        reviewed.lastReviewDate = reviewDate;
        return new CardReview(new Card(reviewed), evaluation, level, waived);
    }

    public boolean isDueOn(LocalDate date) {
        if (level.isStabilized()) {
            return false;
        }
        return lastReviewDate()
                .map(lastReview -> !date.isBefore(lastReview.plusDays(level.reviewDelayInDays())))
                .orElse(true);
    }

    public boolean isOwnedBy(UserId user) {
        return owner.equals(user);
    }

    private Builder toBuilder() {
        Builder builder = new Builder();
        builder.id = id;
        builder.owner = owner;
        builder.module = module;
        builder.metric = metric;
        builder.threshold = threshold;
        builder.tags = tags;
        builder.level = level;
        builder.lastReviewDate = lastReviewDate;
        return builder;
    }

    public CardId id() {
        return id;
    }

    public UserId owner() {
        return owner;
    }

    public ModulePath module() {
        return module;
    }

    public Metric metric() {
        return metric;
    }

    public Threshold threshold() {
        return threshold;
    }

    public Set<Tag> tags() {
        return tags;
    }

    public Level level() {
        return level;
    }

    public Optional<LocalDate> lastReviewDate() {
        return Optional.ofNullable(lastReviewDate);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Card card && id.equals(card.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    public Evaluation evaluate(MeasuredValue measure) {
        return Evaluation.of(metric, measure, threshold);
    }

    private static final class Builder {
        private CardId id;
        private UserId owner;
        private ModulePath module;
        private Metric metric;
        private Threshold threshold;
        private Set<Tag> tags = Set.of();
        private Level level;
        private LocalDate lastReviewDate;
    }
}