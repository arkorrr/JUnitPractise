package Task2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CurrencyConverterTest {

    @Test
    public void testUsdToEur() {
        CurrencyConverter converter = new CurrencyConverter();
        double result = converter.convert(100, "USD", "EUR");
        assertEquals(92.0, result, 0.0001);
    }

    @Test
    public void testEurToUsd() {
        CurrencyConverter converter = new CurrencyConverter();
        double result = converter.convert(92, "EUR", "USD");
        assertEquals(100.0, result, 0.0001);
    }

    @Test
    public void testUsdToGbp() {
        CurrencyConverter converter = new CurrencyConverter();
        double result = converter.convert(100, "USD", "GBP");
        assertEquals(80.0, result, 0.0001);
    }

    @Test
    public void testGbpToJpy() {
        CurrencyConverter converter = new CurrencyConverter();
        double result = converter.convert(80, "GBP", "JPY");
        // 80 GBP → USD → JPY
        // 80 / 0.80 = 100 USD → 100 * 150 = 15000 JPY
        assertEquals(15000.0, result, 0.0001);
    }

    @Test
    public void testInvalidCurrency() {
        CurrencyConverter converter = new CurrencyConverter();
        assertThrows(IllegalArgumentException.class, () -> {
            converter.convert(100, "USD", "RUB");
        });
    }
}
