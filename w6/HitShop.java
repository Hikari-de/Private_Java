import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.NoSuchFileException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import model.BankPaymentService;
import model.BirthdayCake;
import model.Coke;
import model.Comedy;
import model.Cupcake;
import model.Customer;
import model.Detective;
import model.GeneralProduct;
import model.Heliotrope;
import model.Horror;
import model.MoMoPaymentService;
import model.Order;
import model.OrderFileStore;
import model.OrderService;
import model.OrderServiceImpl;
import model.PaymentService;
import model.Perishable;
import model.Product;
import model.ProductService;
import model.ProductServiceImpl;
import model.Romance;
import model.Rose;
import model.SciFi;
import model.Tea;

public class HitShop {
    private static final Scanner sc = new Scanner(System.in);
    private static final ProductService productService = new ProductServiceImpl();
    private static final OrderService orderService = new OrderServiceImpl(sc);
    private static final OrderFileStore orderFileStore = new OrderFileStore("orders.txt");

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = sc.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("This field must not be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return LocalDate.parse(sc.nextLine().trim(), DATE_FORMAT);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use dd/MM/yyyy (e.g. 20/11/2026).");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static Product createBook(String id, String name, double price, int stock) {
        System.out.println("\n--- Book genre ---");
        System.out.println("1. Romance");
        System.out.println("2. Comedy");
        System.out.println("3. Detective");
        System.out.println("4. Sci-Fi");
        System.out.println("5. Horror");
        int genre = readInt("Enter genre: ");
        if (genre < 1 || genre > 5) {
            System.out.println("Invalid genre.");
            return null;
        }

        String author = readText("Enter author: ");
        int pages = readInt("Enter page count: ");
        int year = readInt("Enter publish year: ");

        switch (genre) {
            case 1:
                return new Romance(id, name, price, stock, author, pages, year);
            case 2:
                return new Comedy(id, name, price, stock, author, pages, year);
            case 3:
                return new Detective(id, name, price, stock, author, pages, year,
                        readText("Enter setting (Gothic, Victorian...): "));
            case 4:
                return new SciFi(id, name, price, stock, author, pages, year,
                        readText("Enter setting (space, future...): "));
            default:
                return new Horror(id, name, price, stock, author, pages, year,
                        readInt("Enter minimum age: "));
        }
    }

    private static Product createCake(String id, String name, double price, int stock) {
        System.out.println("\n--- Cake type ---");
        System.out.println("1. Cupcake");
        System.out.println("2. Birthday cake");
        int type = readInt("Enter cake type: ");
        if (type < 1 || type > 2) {
            System.out.println("Invalid cake type.");
            return null;
        }

        String brand = readText("Enter brand: ");
        String flavor = readText("Enter flavor: ");
        int calories = readInt("Enter calories: ");
        LocalDate expiry = readDate("Enter expiry date (dd/MM/yyyy): ");

        if (type == 1) {
            return new Cupcake(id, name, price, stock, brand, flavor, calories,
                    readInt("Enter pieces per box: "), expiry);
        }
        return new BirthdayCake(id, name, price, stock, brand, flavor, calories,
                readText("Enter message on cake: "), expiry);
    }

    private static Product createDrink(String id, String name, double price, int stock) {
        System.out.println("\n--- Drink type ---");
        System.out.println("1. Coke");
        System.out.println("2. Tea");
        int type = readInt("Enter drink type: ");
        if (type < 1 || type > 2) {
            System.out.println("Invalid drink type.");
            return null;
        }

        int ml = readInt("Enter volume (ml): ");
        boolean sugarFree = readText("Sugar-free? (y/n): ").equalsIgnoreCase("y");

        if (type == 1) {
            return new Coke(id, name, price, stock, ml, sugarFree,
                    readDate("Enter expiry date (dd/MM/yyyy): "));
        }
        String flavor = readText("Enter flavor: ");
        return new Tea(id, name, price, stock, ml, flavor, sugarFree,
                readDate("Enter expiry date (dd/MM/yyyy): "));
    }

    private static Product createFlower(String id, String name, double price, int stock) {
        System.out.println("\n--- Flower type ---");
        System.out.println("1. Rose");
        System.out.println("2. Heliotrope");
        int type = readInt("Enter flower type: ");
        if (type < 1 || type > 2) {
            System.out.println("Invalid flower type.");
            return null;
        }

        String origin = readText("Enter origin: ");
        String colour = readText("Enter colour: ");
        LocalDate expiry = readDate("Enter expiry date (dd/MM/yyyy): ");

        if (type == 1) {
            return new Rose(id, name, price, stock, origin, colour, expiry);
        }
        return new Heliotrope(id, name, price, stock, origin, colour, expiry);
    }

    public static void addOrder() {
        String orderId = readText("Enter order ID: ");

        System.out.println("\n===== CUSTOMER INFO =====");
        String customerId = readText("Enter customer ID: ");
        String customerName = readText("Enter customer name: ");
        String phone = readText("Enter customer phone: ");
        Customer customer = new Customer(customerId, customerName, phone);

        System.out.println("\n=== Choose product group ===");
        System.out.println("1. GeneralProduct");
        System.out.println("2. Book");
        System.out.println("3. Cake");
        System.out.println("4. Drink");
        System.out.println("5. Flower");
        int group = readInt("Enter your choice: ");

        if (group < 1 || group > 5) {
            System.out.println("Invalid product group.");
            return;
        }

        String id = readText("Enter product ID: ");
        if (productService.existsById(id)) {
            System.out.println("Product ID already exists.");
            return;
        }

        String name = readText("Enter product name(like your choice): ");

        double price = readDouble("Enter product price: ");
        if (price <= 0) {
            System.out.println("Price must be greater than 0.");
            return;
        }

        int stock = readInt("Enter product stock: ");
        if (stock < 0) {
            System.out.println("Stock must not be negative.");
            return;
        }

        Product product;
        switch (group) {
            case 1:
                product = new GeneralProduct(id, name, price, stock);
                break;
            case 2:
                product = createBook(id, name, price, stock);
                break;
            case 3:
                product = createCake(id, name, price, stock);
                break;
            case 4:
                product = createDrink(id, name, price, stock);
                break;
            default:
                product = createFlower(id, name, price, stock);
        }
        if (product == null) {
            return;
        }

        int quantity = readInt("Enter quantity: ");
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0.");
            return;
        }

        if (quantity > product.getStock()) {
            System.out.println("Not enough stock. Available: " + product.getStock());
            return;
        }

        try {
            orderService.addOrder(new Order(orderId, customer, product, quantity));
            productService.addProduct(product);
            System.out.println("Order added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateOrder() {
        orderService.printOrders();
        try {
            orderService.updateOrder(readText("Enter order ID to update: "));
            System.out.println("Order updated successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteOrder() {
        orderService.printOrders();
        try {
            orderService.deleteOrder(readText("Enter order ID to delete: "));
            System.out.println("Order deleted successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void checkExpensive() {
        try {
            Product product = productService.findById(readText("Enter product ID: "));
            if (product.isExpensive()) {
                System.out.println(product.getName() + " is expensive.");
            } else {
                System.out.println(product.getName() + " is not expensive.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void checkExpiry() {
        try {
            Product product = productService.findById(readText("Enter product ID: "));
            if (product instanceof Perishable p) {
                if (p.isExpired()) {
                    System.out.println(product.getName() + " expired on "
                            + p.getExpiryDate().format(DATE_FORMAT)
                            + " (" + (-p.daysLeft()) + " days ago).");
                } else {
                    System.out.println(product.getName() + " is valid until "
                            + p.getExpiryDate().format(DATE_FORMAT)
                            + " (" + p.daysLeft() + " days left).");
                }
            } else {
                System.out.println(product.getName() + " has no expiry date.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void saveOrders() {
        try {
            orderFileStore.save(orderService.getAll());
            System.out.println("Lưu danh sách đơn hàng thành công.");
        } catch (IOException e) {
            System.out.println("Không thể ghi file.");
        }
    }

    public static void readOrders() {
        try {
            for (String line : orderFileStore.readLines()) {
                System.out.println(line);
            }
        } catch (NoSuchFileException e) {
            System.out.println("Không tìm thấy file orders.txt.");
        } catch (IOException e) {
            System.out.println("Không thể đọc file.");
        }
    }

    public static void payOrder() {
        String orderId = readText("Enter order ID to pay: ");

        System.out.println("1. MoMo");
        System.out.println("2. HITBank");
        int method = readInt("Choose payment method: ");

        PaymentService paymentService;
        if (method == 1) {
            paymentService = new MoMoPaymentService();
        } else if (method == 2) {
            paymentService = new BankPaymentService();
        } else {
            System.out.println("Invalid payment method.");
            return;
        }
        paymentService.pay(orderId);
    }

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        int choice;

        do {
            System.out.println("\n===== HITSHOP - Management =====");
            System.out.println("1. Add");
            System.out.println("2. View all orders");
            System.out.println("3. Modified order");
            System.out.println("4. Remove order");
            System.out.println("5. Check if a product is expensive");
            System.out.println("6. Pay order");
            System.out.println("7. Save orders to file");
            System.out.println("8. Read orders from file");
            System.out.println("9. Check expiry date");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số nguyên.");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    addOrder();
                    break;
                case 2:
                    orderService.printOrders();
                    break;
                case 3:
                    updateOrder();
                    break;
                case 4:
                    deleteOrder();
                    break;
                case 5:
                    checkExpensive();
                    break;
                case 6:
                    payOrder();
                    break;
                case 7:
                    saveOrders();
                    break;
                case 8:
                    readOrders();
                    break;
                case 9:
                    checkExpiry();
                    break;
                case 0:
                    System.out.println("Thank you for using HIT SHOP!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);

        sc.close();
    }
}
