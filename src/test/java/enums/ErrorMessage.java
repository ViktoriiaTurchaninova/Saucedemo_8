package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ErrorMessage {
    LOCKED_OUT_USER_MSG("Epic sadface: Sorry, this user has been locked out."),
    PASSWORD_REQUIRED("Epic sadface: Password is required"),
    UNREGISTERED_USER("Epic sadface: Username and password do not match any user in this service"),
    USERNAME_REQUIRED("Epic sadface: Username is required");

    private final String displayMsg;
}
