package fr.esgi.cleancode.reviewercode.notification.domain;

import fr.esgi.cleancode.reviewercode.user.domain.UserId;

@FunctionalInterface
public interface ReviewReminderNotifier {

	void remind(UserId user);
}
