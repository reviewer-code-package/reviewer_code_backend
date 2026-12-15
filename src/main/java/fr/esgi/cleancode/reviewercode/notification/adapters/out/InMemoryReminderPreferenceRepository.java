package fr.esgi.cleancode.reviewercode.notification.adapters.out;


import fr.esgi.cleancode.reviewercode.notification.domain.ReminderPreference;
import fr.esgi.cleancode.reviewercode.notification.domain.ReminderPreferenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class InMemoryReminderPreferenceRepository implements ReminderPreferenceRepository {

	 @Override
	    public List<ReminderPreference> findAll() {
	        return List.of();
	    }
}
