import java.util.Locale;

import application.Invoice;

public class InvoiceTest {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Invoice invoice = new Invoice("1", "Fatura mes de novembro",  10, 10.0);
        System.out.println(invoice.toString());
    }
}