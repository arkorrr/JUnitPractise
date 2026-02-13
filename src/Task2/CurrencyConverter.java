package Task2;

import java.util.HashMap;
import java.util.Map;

public class CurrencyConverter {
    private Map<String, Double> rates = new HashMap<>();

    public CurrencyConverter() {
        rates.put("USD", 1.0);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.80);
        rates.put("JPY", 150.0);
    }

    public double convert(double amount, String fromCurrency, String toCurrency)
    {
        if (!rates.containsKey(fromCurrency) || !rates.containsKey(toCurrency))
        {
            throw new IllegalArgumentException("Неподдерживаемая валюта");
        }
        double amountInUSD = amount / rates.get(fromCurrency);
        return amountInUSD * rates.get(toCurrency);
    }
}
