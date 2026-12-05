package jdkproxy;

import java.lang.reflect.Proxy;

public class Main {

    public static void main(String[] args) {
        NotificationService realService = new NotificationServiceImpl();

        NotificationService proxyService = (NotificationService) Proxy.newProxyInstance(
                        NotificationService.class.getClassLoader(),
                        new Class<?>[]{NotificationService.class},
                        new LoggingHandler(realService)
                );

        proxyService.sendEmail("ahmed@example.com", "JDK Dynamic Proxy");

        System.out.println("----------------");

        proxyService.sendSms("01012345678", "Your order has been shipped.");

        System.out.println("----- Direct Call -----");

        realService.sendEmail("direct@example.com", "Calling the target directly");
    }
}
