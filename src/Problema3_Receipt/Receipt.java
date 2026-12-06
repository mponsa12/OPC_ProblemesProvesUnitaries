package Problema3_Receipt;

import Problema3_Receipt.exceptions.IsClosedException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private final List<ReceiptLine> receiptLines;
    private boolean isClosed;
    private BigDecimal total;

    public Receipt() {
        receiptLines = new ArrayList<>();
        isClosed = false;
        total = new BigDecimal(0);
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        if (isClosed) {
            throw new IsClosedException("El tiquet ja està tancat!");
        }

        ReceiptLine line = new ReceiptLine(pricePerUnit, numUnits);
        receiptLines.add(line);
        total = total.add(line.getPrice());
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (isClosed) {
            throw new IsClosedException("El tiquet ja està tancat!");
        }

        BigDecimal taxes = total.multiply(percent).divide(BigDecimal.valueOf(100), 2, RoundingMode.CEILING);

        total = total.add(taxes);
        isClosed = true;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
