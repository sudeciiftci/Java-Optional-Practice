import java.util.Optional;

public class ProductSearchSystem {

    public static Optional<String> findProduct(int id) {

        if (id == 1) {
            return Optional.of("Laptop");
        }

        if (id == 2) {
            return Optional.of("Phone");
        }

        return Optional.empty();
    }

    public static void main(String[] args) {

        Optional<String> product = findProduct(2);

        System.out.println("Product Found: " + product.isPresent());

        product.ifPresent(p -> System.out.println("Product Name: " + p));

        String result = product.orElse("Product not found");

        String defaultProduct = product.orElseGet(() -> "Unknown Product");

        String productName = product.orElseThrow(
                () -> new RuntimeException("Product does not exist!")
        );

        System.out.println("orElse Result: " + result);
        System.out.println("orElseGet Result: " + defaultProduct);
        System.out.println("orElseThrow Result: " + productName);

        System.out.println("Product Name Length: " + product.map(String::length).get());
    }
}