public class DigitalProduct extends TaxableProduct {
    String downloadUrl;

    public DigitalProduct(String name, double price, String downloadUrl) {
        super(name, price);
        this.downloadUrl = downloadUrl;
    }

    @Override
    public void print() {
        System.out.println("Product: " + name +
                "  Price: $" + price +
                "  Tax: $" + calculateTax() +
                "  Total: $" + (price + calculateTax()) +
                "  Download: " + downloadUrl);
    }
}