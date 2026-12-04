package in.rent360.notificationservice.Notifictation;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String message;

    private String recipient;

    private String subject;

    private String content;

    private LocalDateTime sentTime;

    private NotificationType type;

    private NotificationStatus status;

}
