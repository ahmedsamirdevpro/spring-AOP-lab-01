package jdkproxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class LoggingHandler implements InvocationHandler {

    private final Object target;

    public LoggingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        long start = System.nanoTime();
        System.out.println("[LOG] Method: " + method.getName());
        System.out.println("[LOG] Arguments: " + Arrays.toString(args));

        try {
            Object result = method.invoke(target, args);
            System.out.println("[LOG] Return value: " + result);
            return result;

        } catch (InvocationTargetException exception) {
            throw exception.getCause();

        } finally {
            long duration = System.nanoTime() - start;
            System.out.println("[TIMING] " + method.getName() + " took " + duration + " ns");
        }
    }
}
