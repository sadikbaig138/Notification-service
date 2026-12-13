package in.mirzasAi.notificationservice.services.serviceImpl;

import in.mirzasAi.notificationservice.dto.OtpNotificationDTO;
import in.mirzasAi.notificationservice.model.Notification;
import in.mirzasAi.notificationservice.model.NotificationStatus;
import in.mirzasAi.notificationservice.repository.NotificationRepository;
import in.mirzasAi.notificationservice.services.INotificationService;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.internals.Acknowledgements;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    private final INotificationService emailNotificationService;

    private final NotificationRepository repository;
    public KafkaConsumerService(EmailNotificationServiceImpl service,NotificationRepository repository){
        this.emailNotificationService=service;
        this.repository=repository;
    }

    @KafkaListener(topics = "otp-notification",groupId = "notification-group")
    public void consumeNotification(OtpNotificationDTO dto){
        log.info("Notification consume ..... {}",dto.eventId());
        Notification notification= new Notification();
        try{
            if(dto.userId()!=null){
                notification.setUserId(dto.userId());
            }
            notification.setSubject(emailNotificationService.getSubject(dto.subject()));
            notification.setRecipient(dto.email());
            notification.setMessage(dto.passCode());
            notification.setStatus(NotificationStatus.PROCESSING);
            this.repository.save(notification);
            this.emailNotificationService.sendNotification(notification);
            notification.setStatus(NotificationStatus.SUCCESS);
            this.repository.save(notification);
        } catch (Exception e) {
            notification.setStatus(NotificationStatus.FAILED);
            this.repository.save(notification);
            throw new RuntimeException(e);               
        }
    }
}
