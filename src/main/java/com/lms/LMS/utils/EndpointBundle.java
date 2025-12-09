package com.lms.LMS.utils;

public final class EndpointBundle {
    public static final String BASE_URL = "/api/v1";
    private static final String SEARCH = "/search";
    public static final String SETTINGS = "/settings";
    public static final String ID = "/{id}";

    //------------------Login-----------------------------
    public static final String LOGIN = BASE_URL+"/auth/login";

    //------------------Settings--------------------------
    public static final String EMPLOYEE = BASE_URL+SETTINGS+"/employees";
    public static final String COMPANY = BASE_URL+SETTINGS+"/company";

    //add employee
    public static final String EMPLOYEE_CREATE = "/{companyId}/{departmentId}/{designationId}/{roleId}/add";

    //------------------ADD Employee-----------------------
    public static final String EMPLOYEE_GET = "/{companyId}/roles/{roleId}/employees";

}
