package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ButtonNaming {
    ADD_TO_CART("Add to cart"),
    REMOVE("Remove"),
    CHECKOUT("Checkout"),
    LOGIN("Login"),
    CONTINUE_SHOPPING("Continue Shopping"),
    CANCEL("Cancel"),
    CONTINUE("Continue"),
    FINISH("Finish"),
    BACK_HOME("Back Home"),
    GENERATE_PDF_ORDER("Generate PDF order");

    private final String buttonName;
}
