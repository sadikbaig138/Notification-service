package in.mirzasAi.notificationservice.services;

import in.mirzasAi.notificationservice.model.Notification;
import in.mirzasAi.notificationservice.model.NotificationType;
import lombok.Builder;

public interface INotificationService {
    NotificationType getType();
    void sendNotification(Notification notification) throws Exception;

    default String getSubject(String type){
        switch (type){
            case "userCreation" -> {
                 return "OTP regarding User creation by Mirza's-Ai";
            }
            case "forgotPassword" ->{
                return "OTP regarding password reset by Mirza's-Ai";
            }
        }
        return type;
    };
}
