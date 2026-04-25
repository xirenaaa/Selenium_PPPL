package com.automation.data;

public class TestData {
    private TestData() {}
    public static final String VALID_USERNAME      = "standard_user";
    public static final String LOCKED_USERNAME     = "locked_out_user";
    public static final String VALID_PASSWORD      = "secret_sauce";
    public static final String INVALID_USERNAME    = "invalid_user";
    public static final String INVALID_PASSWORD    = "invalid_password";
    public static final String EMPTY               = "";
    public static final String ERROR_WRONG_CREDENTIALS =
            "Username and password do not match";
    public static final String ERROR_USERNAME_REQUIRED =
            "Username is required";
    public static final String ERROR_PASSWORD_REQUIRED =
            "Password is required";
    public static final String ERROR_LOCKED_USER =
            "Sorry, this user has been locked out";
}