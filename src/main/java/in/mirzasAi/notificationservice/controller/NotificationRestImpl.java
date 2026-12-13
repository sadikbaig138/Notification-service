package in.mirzasAi.notificationservice.controller;


import in.mirzasAi.notificationservice.model.Notification;
import in.mirzasAi.notificationservice.dto.NotificationRequestDTO;
import in.mirzasAi.notificationservice.services.serviceImpl.NotificationServiceImpl;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
public class NotificationRestImpl {

    private final NotificationServiceImpl notificationService;

    public NotificationRestImpl(NotificationServiceImpl notificationService) {
        this.notificationService=notificationService;
    }

    @PostMapping("/sendMail")
    public ResponseEntity<Map> sendMail(@RequestBody NotificationRequestDTO request) {
    	CompletableFuture<Notification> future= notificationService.sendMailNotification(request);
    	Map map=new HashMap<>();
    	map.put("status", "Queue");
    	map.put("Message", "Notification will sent shortly!!!!!");
    	return ResponseEntity.accepted().body(map);
    }
}
