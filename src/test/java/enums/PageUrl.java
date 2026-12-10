package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum PageUrl {
    INVENTORY("inventory.html"),
    CART("cart.html"),
    CHECKOUT1("checkout-step-one.html"),
    CHECKOUT2("checkout-step-two.html"),
    CHECKOUT_COMPLETE("checkout-complete.html");

    private final String pageUrl;
}
