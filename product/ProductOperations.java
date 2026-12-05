
public interface ProductOperations {

    void addProduct(Product product);

    void viewProducts();

    void searchProduct(int productId);

    void updateProduct(Product product);

    void deleteProduct(int productId);

    void viewLowStockProducts();
}
