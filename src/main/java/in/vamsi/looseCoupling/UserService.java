package in.vamsi.looseCoupling;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class UserService {

    NotificationAdaptor notificationAdaptor;

    @Autowired
    public UserService(@Qualifier("emailNotifImpl") NotificationAdaptor notificationAdaptor){
        this.notificationAdaptor = notificationAdaptor;
    }

    public void notify(String message){

        notificationAdaptor.sendNotification(message);
    }

    // using this fo field injection
    public UserService(){

    }

    // setter injection
    public void setNotificationAdaptor(NotificationAdaptor notificationAdaptor) {
        this.notificationAdaptor = notificationAdaptor;
    }
}
