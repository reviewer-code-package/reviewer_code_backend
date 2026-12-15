package fr.esgi.cleancode.reviewercode.notification.domain;

import java.util.List;

@FunctionalInterface
public interface ReminderPreferenceRepository {

	List<ReminderPreference> findAll();
}
