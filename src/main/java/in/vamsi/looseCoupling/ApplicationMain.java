package in.vamsi.looseCoupling;

public class ApplicationMain {

    public static void main(String[] args) {

        NotificationAdaptor notificationAdaptor = new EmailNotifImpl();
        UserService userService = new UserService(notificationAdaptor);
        userService.notify("VamsiCho");

        NotificationAdaptor notificationAdaptor1 = new SMSnotifi();
       // notificationAdaptor1.sendNotification("vamsiChitra");

        // Constructor Injectin;
        UserService userService1 = new UserService(notificationAdaptor1);
        userService1.notify("Hey Hii vamsi");


        // Field Injection
        UserService userService2 = new UserService();
        userService2.notificationAdaptor = notificationAdaptor;
        userService2.notify("Field Injection Type oh DI");

        //setter Injection
        UserService userService3 = new UserService();
        userService3.setNotificationAdaptor(notificationAdaptor);
        userService3.notify("Setter Injection");
    }
}
