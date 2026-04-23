package main;

import java.math.BigDecimal;

public record Dimensions(BigDecimal length, BigDecimal width, BigDecimal depth) {

    public boolean canHold(Dimensions dimensions) {
        return this.width.compareTo(dimensions.width) >= 0 &&
                this.length.compareTo(dimensions.length) >= 0 &&
                this.depth.compareTo(dimensions.depth) >= 0;
    }

}