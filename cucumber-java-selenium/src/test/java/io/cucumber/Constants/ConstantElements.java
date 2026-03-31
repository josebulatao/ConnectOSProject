
package io.cucumber.Constants;


public class ConstantElements {
    public static String TABLE_ELEMENT = "//*[@id='content']/ul/li/a[contains(text(), '%s')]";
    public static String BASIC_AUTH_PAGE_TITLE = "//*[@id='content']/div/h3";
    public static String BASIC_AUTH_PAGE_DESCRIPTION = "//*[@id='content']/div/p";
    public static String LOGIN_URL = "https://%s:%s@the-internet.herokuapp.com/basic_auth";
    public static String TABLE_NAME = "//table[@id='%s']";
}