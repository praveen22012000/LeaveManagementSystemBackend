package com.lms.LMS.utils;

public class ValidationMessage {
    // General Success/Failure Messages
    public static final String SUCCESSFUL = "Success";
    public static final String SAVED_SUCCESSFUL = "Saved successfully";
    public static final String SAVE_FAILED = "Save Failed";
    public static final String UPDATED_SUCCESSFULLY = "Updated successfully";
    public static final String UPDATED_FAILED = "Update failed";
    public static final String DELETE_SUCCESS = "Delete successfully";
    public static final String DELETE_FAILED = "Delete Failed";
    public static final String RETRIEVED = "Retrieved Successfully";
    public static final String RETRIEVED_SUCCESSFUL = "Retrieved Successfully";
    public static final String RETRIEVED_FAILED = "Retrieve Failed";
    public static final String NOT_FOUND = "Not found";
    public static final String NO_RECORD_FOUND = "Role does not exist..!";

    // Exception Handler
    public static final String FOREIGN_KEY_CONSTRAINT = "Unable to Delete: This Record is linked to another record";
    public static final String DUPLICATE_ENTRY = "Duplicate Entry: This data already exists in the database";
    public static final String WRONG_API_METHOD = "Wrong API method: Please ensure that your API method is correct";
    public static final String WRONG_ENDPOINT = "Wrong API path: Please ensure that your API path is correct";
    public static final String WRONG_JSON = "JSON is not in a valid format";
    public static final String MIN_REQUIREMENT = "At least one attribute must be present";
    public static final String EXIST = "Already Exist";
    public static final String MISS_FIELD_REQUIREMENT = "Must be field";
    public static final String ALREADY_EXIST = "Already exist";

    // Login / Authentication
    public static final String INVALID_CREDENTIAL = "Invalid email or password";
    public static final String PASSWORD_NOT_EMPTY = "Password is required";
    public static final String PASSWORD_MIN_LENGTH = "Password must be at least 6 characters";

    // Invalid Fields
    public static final String INVALID_ID = "Invalid ID: No value present";
    public static final String INVALID_INPUT = "Input data is not valid. Please check the fields";
    public static final String INVALID_PARAMETER = "Invalid Parameter";

    // Authorization / Access
    public static final String UNAUTHORIZED = "You are not authorized to perform this action";

    // General Input Errors
    public static final String MISMATCH_INPUT = "Input is not in a valid format.";
    public static final String MISMATCH_FIELD = "Required field missing";
    public static final String MISMATCH_PARAMS = "Page and size parameters must be valid";

    // OTP / Verification
    public static final String OTP_NOT_FOUND = "OTP not found";
    public static final String INVALID_OTP = "Invalid OTP";
    public static final String MISSING_PARAMETER = "Missing or invalid parameter";

    // URL / Endpoint Errors
    public static final String INVALID_URL = "Invalid Endpoint";
    public static final String BAD_REQUEST = "Bad Request"; // chnaged

    // Email
    public static final String EMAIL_NOT_EMPTY = "Please enter an email address";
    public static final String INVALID_EMAIL = "An email should be in Valid Format(your-email@example.com)";
    public static final String INVALID_NAME = "Firstname can contain only A-Z or a-z characters";
    public static final String EMAIL_NOT_FOUND = "Email not found";

    // Token Messages
    public static final String TOKEN_EXPIRED = "Token expired";
    public static final String TOKEN_INVALID = "Token is invalid";
    public static final String TOKEN_MISSING = "Token missing";

    public static final String INTERNAL_SERVER_ERROR = "Internal Server Error";

    // Employee - Tharsiga
    // Get All Company Employee
    public static final String COMPANY_ID_MISS = "Missing required parameter 'companyId' must be included";
    public static final String COMPANY_ID_NOT_EXIST = "The provided company_id does not exist";
    public static final String COMPANY_ID_EXIST_NOT_EMPLOYEE = "The company exists, but no employees are available";
    public static final String COMPANY_ID_EXIST_NOT_EMPLOYEE_FOR_PAGE = "The company exists, but no employees are available for this page";
    public static final String EMPLOYEE_ID_NOT_FOUND = "Employee Id Not Found";
    public static final String EXPERIENCE_REQUIRED = "Experience is required";
    public static final String EXPERIENCE_INVALID = "Experience cannot be negative";
    public static final String EXPERIENCE_TOO_HIGH = "Experience cannot exceed 50 years";

    // Invalid Page Size Exception - Tharsiga
    public static final String INVALID_PAGE_SIZE_MSG = "Invalid page size: must be greater than 0.";
    public static final String INVALID_PAGE_INDEX_MSG = "Page index must not be less than 0.";

    // Global Exception - Tharsiga
    public static final String FOREIGN_KEY = "Foreign key constraint fails";
    public static final String UNKNOWN_ERROR = "Unknown Error";
    public static final String UNKNOWN_FIELD = "Unknown Field";
    public static final String INVALID_VALUE = "Invalid value for ";
    public static final String VALIDATION_FAILED = "Validation Failed: One or more fields are invalid";

    // suruththika-add employee
    public static final String EMAIL_ALREADY_EXISTS = "Email already exists";
    public static final String COMPANY_NOT_FOUND = "Company not found";
    public static final String DEPARTMENT_NOT_FOUND = "Department not found";
    public static final String DESIGNATION_NOT_FOUND = "Designation not found";
    public static final String ROLE_NOT_FOUND = "Role not found";
    public static final String PASSWORD_TOO_SHORT = "Password must be at least 8 characters long";
    public static final String NAME_CANNOT_BE_EMPTY = "Name cannot be empty";
    public static final String FIRST_NAME_INVALID = "First name must be alphabetic characters only";
    public static final String LAST_NAME_INVALID = "Last name must be alphabetic characters only";
    public static final String FIELD_MISSING = "Required field is missing";
    public static final String COMPANY_ID_REQUIRED = "Company ID is required and must be a valid number";
    public static final String DEPARTMENT_ID_REQUIRED = "Department ID is required and must be a valid number";
    public static final String DESIGNATION_ID_REQUIRED = "Designation ID is required and must be a valid number";
    public static final String ROLE_ID_REQUIRED = "Role ID is required and must be a valid number";
    public static final String EMAIL_CONFIG_NOT_FOUND = "Email configuration not found";
    public static final String INVALID_UNREACHABLE_EMAIL = "Invalid or unreachable email address";

    // suruththika-Get All role employee with pagination
    public static final String PAGE_AND_SIZE_REQUIRED = "Both 'page' and 'size' parameters must be provided together.";
    public static final String ROLE_ID_MISS ="Missing required parameter 'roleId' must be included";
    public static final String ROLE_HAS_NO_EMPLOYEE = "This role exists, but no employees are assigned to it.";
    public static final String ROLE_HAS_NO_EMPLOYEE_FOR_PAGE = "This role exists, but no employees are available for this page.";
    public static final String COMPANY_AND_ROLE_ID_REQUIRED = "Company ID and Role ID are required";
    public static final String INVALID_PAGE_AND_SIZE = "Invalid page number or size. Page must be 0 or greater, and size must be greater than 0.";
    public static final String DESIGNATION_ALPHABETIC = "Designation name must contain only alphabetic characters";

    // Company - Tharsiga
    // Get By ID
    public static final String COMPANY_ID_MISSING = "Company ID is required but missing or invalid parameter";
    public static final String COMPANY_NOT_FIND = "Company not found";
    // public static final String COMPANY_NOT_FOUND = "Company not found with id";

    public static final String COMPANY_EXIST = "Company already exists";
    public static final String EMAIL_EXIST = "Email already exists";
    public static final String COMPANY_NAME_INVALID = "Company name must be letters";
    public static final String PHONE_NUMBER_EXIST = "Phone number already exists";
    public static final String CAMPANY_NEGATIVE = "CompanyId can't be negative";

    public static final String ACCESS_REVOKED = "Access Revoked";

    //Department
    public static final String DEPARTMENT_ID_INVALID="Department id can't be negative";

    //Update Department
    public static final String DEPARTMENT_EXISTS= "DEPARTMENT_ALREADY_EXISTS";

    // getDepartmentById
    public static final String DEPARTMENT_ID_MISSING = "Department ID is required but missing or invalid parameter";

    // Department
    public static final String DEPARTMENT_NAME = "Department Name is Required";
    public static final String NAME = "Name must contain only letters";

    // Designation
    public static final String DESIGNATION_ALREADT_EXIST = "Designation already exists in this department";
    public static final String DESIGNATION_NAME_EMPTY = "Designation name cannot be empty";

    // Email-Tharsiga
    // Email Configuration Validation
    public static final String DISPLAY_NAME_REQUIRED = "Display name is required";
    public static final String INVALID_NAME_VALID = "Name can contain only alphabetic characters (A-Z, a-z).";
    public static final String HOST_NAME_REQUIRED = "Host name is required";
    public static final String PORT_REQUIRED = "Port is required";
    public static final String INVALID_PORT = "Port number must be between 1 and 65535";
    public static final String PROTOCOL_REQUIRED = "Protocol is required";
    public static final String EMAIL_CONFIGURATION_ALREADY_EXIST = "Email configuration already exists. You cannot add more than one.";
    public static final String HOSTNAME_ALREADY_EXISTS = "Hostname already exist";
    public static final String EMAIL_CONFIGURE_NOT_FOUND = "Email configuration not found with id: ";

    // LeaveType
    public static final String LEAVE_TYPE_NOT_FOUND = "Leave Type Not Found";

    public static final String LEAVE_TYPE_ALREADY_EXISTS = "Leave Type Already Exists";

    public static final String LEAVE_TYPE_ID_MISSING = "Please mention the LeaveTypeID";
    public static final String LEAVE_TYPE_LETTERS = "Leave type must contain only letters";

    // LeaveTypeUpdate-Yvonne
    public static final String LEAVE_TYPE_CANNOT_BE_EMPTY = "Leave Type name cannot be empty";
    public static final String LEAVE_TYPE_ID_REQUIRED = "Leave type ID is required";

    // LeavePolicy
    public static final String LEAVE_POLICY_NOT_FOUND = "Leave policy not found";
    public static final String LEAVE_POLICY_ALREADY_EXISTS = "Leave policy already exists for this leave type and experience range";
    public static final String INVALID_EXPERIENCE_RANGE = "Minimum experience cannot be greater than maximum experience";
    public static final String INVALID_DAYS_ALLOWED = "Days allowed must be greater than 0";
    public static final String INVALID_CARRY_FORWARD_DAYS = "Max carry forward days cannot exceed days allowed";

    public static final String LEAVE_REQUEST_NOT_FOUND = "Leave request not found";
    public static final String INVALID_DATE_RANGE = "Start date cannot be after end date";
    public static final String HALF_DAY_TYPE_REQUIRED = "Half day type is required when half day is true";
    public static final String INVALID_TO_EMAIL = "To email address not found in system";
    public static final String INVALID_CC_EMAIL = "CC email address not found in system";
    public static final String TO_EMAIL_ROLE_REQUIRED = "To email must have the configured role for this company";
    public static final String CC_EMAIL_ROLE_REQUIRED = "CC emails must have one of the configured roles for this company";
    public static final String LEAVE_REQUEST_ALREADY_PROCESSED = "Cannot update leave request that has already been processed";
    public static final String INVALID_STATUS_TRANSITION = "Invalid status transition";
    public static final String EMAIL_SEND_FAILED = "Failed to send email notification";

    // LeaveNotificationConfig
    public static final String NOTIFICATION_CONFIG_NOT_FOUND = "Leave notification configuration not found";
    public static final String NOTIFICATION_CONFIG_NOT_CONFIGURED = "Leave notification not configured for this company";
    public static final String INVALID_ROLE_NAME = "Invalid role name. Supported roles: HR, TeamLead, Manager, ProjectManager, CTO, Finance, Admin";
    public static final String TO_EMAIL_ROLE_MISMATCH = "To email must match configured role";
    public static final String CC_EMAIL_ROLE_MISMATCH = "CC emails must match configured roles";
    public static final String DUPLICATE_NOTIFICATION_CONFIG = "Notification configuration already exists for this company";
    //LeaveTypeUpdate-Yvonne
   // public static final String LEAVE_TYPE_CANNOT_BE_EMPTY ="Leave Type name cannot be empty";
//Leave Policy
    public static final String MIN_EXP_REQ= "Minimum experience is required";
    public static final String MAX_EXP_REQ= "Maximum experience is required";
    public static final String DAYS_ALLOWED= "Days allowed must be greater than zero";
    public static final String MAX_CARRY_FORWARD_REQUIRED = "Max carry forward days required when carry forward is enabled";
    public static final String LEAVE_POLICY_ALREADY_EXIST = "Leave policy already exists for this leave type";

    //LeavePolicy
  //  public static final String LEAVE_TYPE_ID_REQUIRED ="Leave type id required";
 //   public static final String INVALID_DAYS_ALLOWED = "Invalid days allowed";
    public static final String LEAVE_POLICY_NOT_FOUND_ANY = "Leave policy not found";

    //Leave Request
//    public static final String LEAVE_TYPE_ID_REQUIRED = "LEAVE_TYPE_ID_REQUIRED";
//    public static final String INVALID_DAYS_ALLOWED = "INVALID_DAYS_ALLOWED";
  //  public static final String LEAVE_POLICY_NOT_FOUND = "Leave policy not found with id";
    public static final String MIN_EXPERIENCE_N0_NEGATIVE = "Minimum experience cannot be negative";
    public static final String MAX_EXPERIENCE_N0_NEGATIVE = "Maximum experience cannot be negative";
    public static final String MAX_CARRY_FORWARD_NO_NEGATIVE= "Max carry forward days cannot be negative";

    //Settings_4
    public static final String CC_CONFIGURATION_UPDATE = "CC configuration updated successfully for role";
    public static final String TO_RECIPIENT = "TO recipient fetched successfully";
    public static final String TO_ROLE_NOT_FOUND = "TO role not found";
    public static final String FOR_ROLE_NOT_FOUND = "For role not found: ";
    public static final String CC_ROLE_NOT_FOUND = "CC role not found: ";
    public static final String EMPLOYEE_NO_ROLE = "Employee has no roles assigned: ";
    public static final String NO_EMPLOYEE = "No employee found with ";
    public static final String ROLE_COMPANY = " role in this company";
    public static final String NO_CC_CONFIGURATION = "No CC configuration found for roles: ";
    public static final String NO_EMPLOYEE_FOUND_CONFIGURATION = "No employees found with configured CC roles in this company";
    public static final String LEAVE_TYPE_NOT_FOUND_ID = "Leave type not found with id: ";
    public static final String TO_EMAIL_EMPLOYEE = "To email must be an employee with ";
    public static final String ROLE = " role";
    public static final String CC_EMAIL = "CC email ";
    public static final String NO_ROLES = " must have one of these roles: ";
    public static final String EMAIL_CONFIGURATION_NOT_FOUND = "Email configuration not found";
    public static final String NEW_LEAVE_REQUEST = "New Leave Request - ";
    public static final String FAILED_TO_SEND = "Failed to send email: ";
    public static final String LEAVE_TYPE_EXIST = "Leave type already exists";
    public static final String WEEKLY_OFF_DAY_REQUIRED ="At least one weekly off day must be selected";
    public static final String YEAR_IS_REQUIRED ="Year is required";

    public static final String UNAUTHORIZED_LEAVE_EDIT = "You are not authorized to edit this leave request";
    public static final String PENDING_ONLY_EDIT = "Only PENDING leave requests can be edited. Current status: ";
    public static final String TO_EMPLOYEE_NOT_FOUND = "TO email employee not found with ID: ";
    public static final String CC_EMPLOYEE_NOT_FOUND = "CC email employee not found with ID: ";






    //Holiday- Tharsiga
    public static final String HOLIDAY_NAME= "Holiday name must not be empty";
    public static final String HOLIDAY_DATE= "Holiday date must not be null";
    public static final String HOLIDAY_TYPE= "Holiday type must not be empty";

    public static final String HOLIDAY_ALREADY_EXISTS = "Holiday already exists";

    public static final String HOLIDAY_NOT_FOUND = "Holiday not found";
    public static final String HOLIDAY_NAME_INVALID = "Holiday name must contain only letters and spaces";


    public static final String HOLIDAYS_NOT_FOUND="Holidays Not found";
    public static final String HOLIDAY_ID_MISSING="Holiday ID is required but missing or invalid parameter ";
    public static final String TO_RECIPIENT_SUCCESSFULLY="TO recipient fetched successfully";

    public static final String FROM_YEAR ="From year is required";
    public static final String TO_YEAR ="To year is required";

    public static final String FOR_ROLE ="For role ID is required";
    public static final String CC_ROLE ="At least one CC role ID is required";

    public static final String COMPANY_ID ="Company ID is required";
    public static final String TO_ROLE_ID ="TO role ID is required";
    public static final String FOR_ROLE_ID ="For role ID is required";
    public static final String CC_ROLE_ID ="At least one CC role ID is required";

    //defect
    public static final String LEAVE_TYPE_NAME_MISSING = "Leave type name missing!";
    public static final String PENDING_COUNT = "Total pending leave requests retrieved successfully";
    public static final String TOTAL_APPROVAL_LEAVE = "Total leave taken";
    public static final String REJECTED_COUNT = "Rejected leave request count retrieved successfully";

}
