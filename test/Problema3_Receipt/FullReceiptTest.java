package Problema3_Receipt;

import Problema3_Receipt.exceptions.IsClosedException;
import Problema3_Receipt.testInterfaces.ReceiptInterfaceTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FullReceiptTest implements ReceiptInterfaceTest {

    Receipt receipt;

    @BeforeEach
    void setUp() throws IsClosedException {
        receipt = new Receipt();
        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addLine(new BigDecimal("5.00"), 3);
    }

    @Override
    @Test
    public void addLineTest() throws IsClosedException {
        BigDecimal pricePerUnit = new BigDecimal("10.50");
        int numUnits = 2;

        receipt.addLine(pricePerUnit, numUnits);

        assertEquals(new BigDecimal("56.00"), receipt.getTotal());
    }

    @Override
    @Test
    public void addTaxesTest() throws IsClosedException {
        BigDecimal percent = new BigDecimal("21.00");

        receipt.addTaxes(percent);

        assertEquals(new BigDecimal("42.35"), receipt.getTotal());
    }
}
