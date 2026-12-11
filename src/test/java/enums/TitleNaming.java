package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum TitleNaming {
    PRODUCTS("Products","Prod"),
    CARTS("Your Cart", ""),
    CHECKOUT("Checkout: Your Information", "");

    private final String displayName;
    private final String shortVersion;

}
