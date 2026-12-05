 class Main {

    public static void main(String[] args) {

        OrderDAO dao = new OrderDAO();

        // 1. Create Customer object
        Customer customer = new Customer(
            1,
            "Rahul",
            "rahul@gmail.com"
        );

        // 2. Create Product object
        Product product = new Product(
            101,
            "Laptop",
            50000
        );

        // 3. Insert customer
        dao.addCustomer(customer);

        // 4. Insert product
        dao.addProduct(product);

        // 5. Create Order object using composition
        Order order = new Order(
            501,
            customer,
            product,
            2
        );

        // 6. Insert order
        dao.addOrder(order);

        // 7. Display order details using JOIN
        System.out.println("\n===== ORDER DETAILS =====");

        dao.displayOrders();
    }
}