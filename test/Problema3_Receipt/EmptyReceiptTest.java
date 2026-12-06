package Problema3_Receipt;

import Problema3_Receipt.exceptions.IsClosedException;
import Problema3_Receipt.testInterfaces.ReceiptInterfaceTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmptyReceiptTest implements ReceiptInterfaceTest {

    Receipt receipt;

    @BeforeEach
    void setUp() {
        receipt = new Receipt();
    }

    @Override
    @Test
    public void addLineTest() throws IsClosedException {
        BigDecimal pricePerUnit = new BigDecimal("12.5");
        int numUnits = 2;

        receipt.addLine(pricePerUnit,numUnits);

        assertEquals(new BigDecimal("25.0"), receipt.getTotal());
    }

    @Override
    @Test
    public void addTaxesTest() throws IsClosedException {
        BigDecimal percent = new BigDecimal("21.00");

        receipt.addTaxes(percent);

        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }
}
