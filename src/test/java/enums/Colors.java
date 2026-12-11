package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Colors {
    RED("rgba(226, 35, 26, 1)", "rgb(226, 35, 26)"),
    WHITE("rgba(255, 255, 255, 1)", "rgb(255, 255, 255)"),
    GREEN("rgba(61, 220, 145, 1)", "rgb(61, 220, 145)"),
    BLACK("rgba(19, 35, 34, 1)", "19, 35, 34");

    private final String rgba;
    private final String rgb;
}
