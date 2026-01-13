package com.lms.LMS.utils;

public final class EndpointBundle {
    public static final String BASE_URL = "/api/v1";
    private static final String SEARCH = "/search";
    public static final String SETTINGS = "/settings";
    public static final String LEAVEMANAGEMENT = "/leavemanagement";
    public static final String ID = "/{id}";

    public static final String AUTH = BASE_URL + "/auth";

    //------------------Login-----------------------------
    public static final String LOGIN = "/login";
    public static final String LOGOUT = "/logout";

    public static final String UPDATE = "/update";
    public static final String OTP = "/otp";
    public static final String OTP_VERIFY = OTP + "/verify";

    // ------------------Settings--------------------------
    public static final String EMPLOYEE = BASE_URL + SETTINGS + "/employees";
    public static final String COMPANY = BASE_URL + SETTINGS + "/company";
    public static final String ROLE = BASE_URL + SETTINGS + "/roles";
    public static final String DEPARTMENT = BASE_URL + SETTINGS + "/department";
    public static final String DESIGNATION = BASE_URL + SETTINGS + "/designation";
    public static final String EMAIL = BASE_URL + SETTINGS + "/email";
    public static final String LEAVEPOLICY= BASE_URL+SETTINGS + "/leavepolicy";
    public static final String LEAVECONFIGURATION = BASE_URL + SETTINGS + "/leaveConfiguration";

    //------------------Add employee-----------------------
    public static final String EMPLOYEE_CREATE = "/employees/add";

    // ------------------GET all Role Employee-----------------------
    public static final String EMPLOYEES = BASE_URL + SETTINGS;
    public static final String EMPLOYEE_GET_ALL = "/employees";
    public static final String EMPLOYEE_DELETE = "/employees/{id}";
    public static final String EMPLOYEE_GETBYID = "/employees/{id}";
    public static final String EMPLOYEE_PUT = "/employees/{id}";
    public static final String EMPLOYEE_GET = "/company/{companyId}/roles/{roleId}/employees";

    //------ LEAVE APPROVAL--------------------------------------

    public static final String LEAVE="/leave";
    public static final String LEAVE_APPROVAL=BASE_URL+LEAVE;
    public static final String APPROVE="/approve";

    public static final String GET_PENDING_APPROVAL="/approvals/pending";

    //------------------Company---------------------------
    public static final String GET_ALL_DEPARTMENT = "/get_all_department";

    //------------------Company---------------------------
    public static final String ADD = "/add";

    //------------------Role Actions---------------------------
    public static final String ROLE_ADD = "/add";
    public static final String ROLE_PUT = "/{id}";
    public static final String ROLE_GET = "/get";

    // ------------------Designation-------------------------
    public static final String DESIGNATION_ADD = "/add";
    // ------------------LeaveType------------------------------
    public static final String LEAVE_TYPE = BASE_URL + LEAVEMANAGEMENT + "/leavetype";
    public static final String LEAVE_TYPE_GETALL = "/get";
    public static final String CREATE_LEAVETYPE = "/add";

    //------------------LeaveType---------------------------------
    public static final String LEAVE_POLICY=BASE_URL+SETTINGS+"/leavepolicy";
    public static final String CREATE_LEAVE_POLICY="/add";

    public static final String LEAVE_REQUEST = BASE_URL + LEAVEMANAGEMENT + "/leaverequest";
    public static final String CREATE_LEAVE_REQUEST = "/add";

    public static final String DELETE_LEAVE_REQUEST = "/{id}";

    public static final String GET_LEAVE_REQUEST_BY_ID = "/{id}";

    public static final String GET_CC_EMAIL_LEAVE_REQUEST = "/cc-email";
    public static final String LEAVE_NOTIFICATION_CONFIG = BASE_URL + LEAVEMANAGEMENT + "/notification-config";

    public static final String CREATE_LEAVE_NOTIFICATION_CONFIG = "/add";

    public static final String ADD_CC_CONFIG_BY_ROLE = "/cc-config/role";

    public static final String GET_TO_RECIPIENT_FOR_LOGGED_IN_EMPLOYEE = "/to-recipient";

    //-------------------Holiday----------------------------------------
    public static final String HOLIDAY = BASE_URL + SETTINGS + "/leaveConfiguration/holidays";

    //Leave Configuration
    public static final String LEAVE_CONFIGURATION_HOLIDAY = BASE_URL + SETTINGS + "/leaveConfiguration/holidays";
    //Holiday
    public static final String HOLIDAY_ADD = "/add";

    // --------------------WeeklyOff--------------------------------
    public static final String WEEKLYOFF = LEAVECONFIGURATION + "/weeklyOff";

    public static final String LEAVE_ALLOCATION = BASE_URL + "/leave-allocation";
    public static final String LEAVE_ALLOCATE = "/allocate";
    public static final String LEAVE_CARRY_FORWARD = "/carry-forward";
    public static final String LEAVE_BALANCE = "/balance/me";
    public static final String LEAVE_BALANCE_EM = "/balance/{employeeId}";
    public static final String WEEKLYOFF_ACTIVE = "/active";


    public static final String COMPANY_BY_EMPLOYEEID = "/employee/{employeeId}";
    public static final String COMPANY_ME= "/me";

    //-----------Report---------------------------

    public static final String REPORT= BASE_URL+"/report/leave_request/get_all";

    public static final String DASHBOARD = BASE_URL + "/dashboard";
    public static final String PENDING_CALCULATE = "/calculatePendingRequest/{status}";
    public static final String TOTAL_LEAVE_TAKEN = "/calculateLeaveTaken";
    public static final String REJECTED_CALCULATE = "/calculateReject/{status}";
}
