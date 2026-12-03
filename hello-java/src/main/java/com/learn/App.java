package com.learn;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class App {

    public static void main(String[] args) {
        String javaVersion = System.getProperty("java.version");
        String javaVendor = System.getProperty("java.vendor");
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println("Hello, Java " + javaVersion + " (" + javaVendor + ")");
        System.out.println("当前时间: " + now);
        System.out.println("JAVA_HOME: " + System.getenv("JAVA_HOME"));
    }

}