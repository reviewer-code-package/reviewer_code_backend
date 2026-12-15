package fr.esgi.cleancode.reviewercode.notification.adapters.out;


import fr.esgi.cleancode.reviewercode.notification.domain.ReviewReminderNotifier;
import fr.esgi.cleancode.reviewercode.user.domain.UserId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingReviewReminderNotifier implements ReviewReminderNotifier{

	 private static final Logger LOGGER = LoggerFactory.getLogger(LoggingReviewReminderNotifier.class);

	    @Override
	    public void remind(UserId user) {
	        LOGGER.info("Time to start the review session, {}", user.value());
	    }
}
