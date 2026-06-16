package in.vamsi.looseCoupling;

import org.springframework.stereotype.Component;

@Component
public class PushNotification implements NotificationAdaptor {

    @Override
    public void sendNotification(String message) {
        System.out.println("Message PushNotification "+ message);
    }
}
