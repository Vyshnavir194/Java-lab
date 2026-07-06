public class Product {

    String productName;
    double price;

    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    static Product createProduct() {
        return new Product("Laptop", 65000);
    }

    void display() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Product p = createProduct();
        p.display();
    }
}