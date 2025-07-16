package org.sikuli.script.runners;

public class ErrorHandlingSingleton {
private static ErrorHandlingSingleton instance;

    private static String stackTrace = "N/A";
    private static String screenshotBase64String = "N/A";

    private ErrorHandlingSingleton() {
    }

    public static ErrorHandlingSingleton getInstance() {
        if (instance == null) {
            instance = new ErrorHandlingSingleton();
        }
        return instance;
    }

    public static String getStackTrace() {
        return stackTrace;
    }

    public static void setStackTrace(String stackTrace) {
        ErrorHandlingSingleton.stackTrace = stackTrace;
    }

        public static String getScreenshotBase64String() {
        return screenshotBase64String;
    }

    public static void setScreenshotBase64String(String screenshotBase64String) {
        ErrorHandlingSingleton.screenshotBase64String = screenshotBase64String;
    }
}