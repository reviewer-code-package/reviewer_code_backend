package fr.esgi.cleancode.reviewercode.notification.application;


import fr.esgi.cleancode.reviewercode.notification.domain.ReminderPreference;
import fr.esgi.cleancode.reviewercode.notification.domain.ReminderPreferenceRepository;
import fr.esgi.cleancode.reviewercode.notification.domain.ReviewReminderNotifier;

import java.time.LocalTime;

public class SendReviewReminders {
	
	  private final ReminderPreferenceRepository reminderPreferenceRepository;
	    private final ReviewReminderNotifier reviewReminderNotifier;

	    public SendReviewReminders(ReminderPreferenceRepository reminderPreferenceRepository,
	                               ReviewReminderNotifier reviewReminderNotifier) {
	        this.reminderPreferenceRepository = reminderPreferenceRepository;
	        this.reviewReminderNotifier = reviewReminderNotifier;
	    }

	    public void handle(LocalTime now) {
	        reminderPreferenceRepository.findAll().stream()
	                .filter(preference -> preference.isDueAt(now))
	                .map(ReminderPreference::user)
	                .forEach(reviewReminderNotifier::remind);
	    }

}