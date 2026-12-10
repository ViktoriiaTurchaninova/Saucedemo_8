package user;

import utils.PropertyReader;

public class UserFactory {
    public static User withStandardPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.standardUser"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withLockedOutPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.lockedOutUser"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withInvalidPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.invalidUser"),
                PropertyReader.getProperty("saucedemo.invalidPassword")
        );
    }
}
