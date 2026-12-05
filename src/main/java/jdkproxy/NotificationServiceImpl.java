package jdkproxy;

public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendEmail(String to, String message) {
        System.out.println(
                "Sending Email to " + to + ": " + message
        );
    }

    @Override
    public void sendSms(String to, String message) {
        System.out.println(
                "Sending SMS to " + to + ": " + message
        );
    }
}
