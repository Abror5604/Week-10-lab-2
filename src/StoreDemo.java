public class StoreDemo {
    public static void main(String[] args) {

        Printable[] items = {
                new Product("Notebook", 5.99),
                new Product("Pen", 1.49),
                new TaxableProduct("Headphones", 49.99),
                new TaxableProduct("Keyboard", 79.99),
                new DigitalProduct("Musor chelak :)", 9.99, "https://store.com/trash-been"),
                new DigitalProduct("TUXUM", 0.99, "https://store.com/egg")
        };

        for (Printable item : items) {
            item.print();
        }

        double totalTax = 0;
        for (Printable item : items) {
            if (item instanceof Taxable) {
                totalTax += ((Taxable) item).calculateTax();
            }
        }

        System.out.println("\nTotal tax collected: $" + totalTax);
    }
}