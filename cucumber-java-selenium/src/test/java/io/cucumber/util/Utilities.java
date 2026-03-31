package io.cucumber.util;

public class Utilities {

    public static String formatXpath(String xpath, String value) {
        return String.format(xpath, value);
    }


}