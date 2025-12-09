package com.lms.LMS.utils;

public final class EndpointBundle {
    public static final String BASE_URL = "/api/v1";
    private static final String SEARCH = "/search";
    public static final String SETTINGS = "/settings";
    public static final String ID = "/{id}";

    //------------------Login-----------------------------
    public static final String AUTH = BASE_URL+"/auth";
    public static final String LOGIN = "/login";
    public static final String OTP = "/otp";
    public static final String OTP_VERIFY = OTP + "/verify";

    //------------------Settings--------------------------
    public static final String EMPLOYEE = BASE_URL+SETTINGS+"/employees";
    public static final String COMPANY = BASE_URL+SETTINGS+"/company";

}