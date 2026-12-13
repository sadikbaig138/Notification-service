package in.mirzasAi.notificationservice.repository;

import in.mirzasAi.notificationservice.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification,Integer> {

}
