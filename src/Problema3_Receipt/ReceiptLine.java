package Problema3_Receipt;

import java.math.BigDecimal;

public class ReceiptLine {
    private BigDecimal price;
    private int numUnits;

    public ReceiptLine (BigDecimal price, int numUnits){
        this.price = price;
        this.numUnits = numUnits;
    }

    public int getNumUnits() {
        return numUnits;
    }

    public BigDecimal getPrice() {
        return price.multiply(BigDecimal.valueOf(numUnits));
    }
}
