package fr.esgi.cleancode.reviewercode.notification.adapters.config;


import fr.esgi.cleancode.reviewercode.notification.application.SendReviewReminders;
import fr.esgi.cleancode.reviewercode.notification.domain.ReminderPreferenceRepository;
import fr.esgi.cleancode.reviewercode.notification.domain.ReviewReminderNotifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationConfiguration {

	 @Bean
	    public SendReviewReminders sendReviewReminders(ReminderPreferenceRepository reminderPreferenceRepository,
	                                                   ReviewReminderNotifier reviewReminderNotifier) {
	        return new SendReviewReminders(reminderPreferenceRepository, reviewReminderNotifier);
	    }
}
