package in.vamsi.looseCoupling;

import org.springframework.stereotype.Component;

@Component
public class SMSnotifi implements NotificationAdaptor{

    @Override
    public void sendNotification(String message) {
        System.out.println("Message SMS "+ message);
    }
}
