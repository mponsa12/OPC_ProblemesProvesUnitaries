package Problema3_Receipt.testInterfaces;

import Problema3_Receipt.Receipt;
import Problema3_Receipt.exceptions.IsClosedException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertThrows;

public interface ReceiptInterfaceTest {

    @Test
    void addLineTest() throws IsClosedException;

    @Test
    void addTaxesTest() throws IsClosedException;

    @Test
    default void getIsClosedExceptionTest() {
        Receipt receipt = new Receipt();
        BigDecimal percent = new BigDecimal("21.00");
        BigDecimal pricePerUnit = new BigDecimal("12.50");
        int numUnits = 2;

        assertThrows(IsClosedException.class, () -> {
            receipt.addTaxes(percent);
            receipt.addLine(pricePerUnit,numUnits);
        });
    }
}
