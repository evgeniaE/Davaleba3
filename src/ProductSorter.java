import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductSorter {

    public void sortByPrice(List<Product> products) {

        products.sort(Comparator.comparingDouble(Product::getPrice));
    }

    public void printProducts(List<Product> products) {

        for (Product p : products) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("სუში", 28.0));
        products.add(new Product("რედბული", 5.50));
        products.add(new Product("ქინდერი", 6.5));
        products.add(new Product("წყალი", 1.0));

        ProductSorter sorter = new ProductSorter();

        System.out.println("Before sorting:");
        sorter.printProducts(products);

        sorter.sortByPrice(products);

        System.out.println("\nAfter sorting:");
        sorter.printProducts(products);
    }
}