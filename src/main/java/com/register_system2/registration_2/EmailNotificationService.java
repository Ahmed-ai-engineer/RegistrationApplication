package com.register_system2.registration_2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.converter.json.GsonBuilderUtils;
import org.springframework.stereotype.Service;

@Service("email")
@Primary
public class EmailNotificationService implements NotificationService {

    @Value("${mail.host}")
    private String host;

    @Value("${mail.port:8083}")
    private String port;

    private User user;
    @Override
    public void send(String message,String recipientEmail) {
        System.out.printf("Recipient: %s",recipientEmail);
        System.out.printf("\nMessage: %s",message);
        System.out.printf("\nHost: %s",host);
        System.out.println("\nPort: "+port);

    }


}
