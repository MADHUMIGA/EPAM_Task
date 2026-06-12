package com.epam.ecommerce.application;

import com.epam.ecommerce.cart.service.CartService;
import com.epam.ecommerce.order.model.Order;
import com.epam.ecommerce.order.service.OrderService;
import com.epam.ecommerce.product.model.Product;
import com.epam.ecommerce.product.service.ProductService;
import com.epam.ecommerce.ui.CartReader;
import com.epam.ecommerce.ui.UserReader;
import com.epam.ecommerce.user.model.User;
import com.epam.ecommerce.user.service.UserService;

import java.util.*;

public class UserController implements Controller{
    private final Scanner scanner=new Scanner(System.in);
    private final ProductService productService=new ProductService();
    private final OrderService orderService=new OrderService();
    private final ProductPrinter productPrinter=new ProductPrinter();
    private final CartReader cartReader=new CartReader(scanner);
    private final CartService cartService=new CartService();
    private final UserService userService=new UserService();
    private final UserReader userReader=new UserReader(userService,scanner);


    @Override
    public void handleUserSession(User user) {
        while (true) {
            try {
                System.out.println("\nUser Dashboard");
                System.out.println("1. View Products");
                System.out.println("2. Search Products");
                System.out.println("3. Add to Cart");
                System.out.println("4. Remove Product");
                System.out.println("5. Checkout");
                System.out.println("6. View Orders");
                System.out.println("7. Edit Profile");
                System.out.println("8. Delete account");
                System.out.println("9. Logout");

                String input = scanner.nextLine();

                if (!input.matches("\\d+")) {
                    System.out.println("Please enter a valid number(1/2/3)");
                    continue;
                }

                int choice = Integer.parseInt(input);

                switch (choice) {

                    case 1 -> {
                        productPrinter.printProducts(productService.getProducts());
                    }

                    case 2 -> {
                        showSearchMenu();
                    }

                    case 3 -> {
                        int productId = cartReader.readProductId();
                        int quantity = cartReader.readQuantity();

                        Product product = productService.getProductById(productId);
                        cartService.addToCart(user, product, quantity);
                        System.out.println("Product added successfully!");
                    }

                    case 4 -> {
                            System.out.println("Enter ProductId: ");
                            int productId = Integer.parseInt(scanner.nextLine());
                            System.out.println("Enter Quantity(enter 0 to remove): ");
                            int quantity = Integer.parseInt(scanner.nextLine());
                            Product product = productService.getProductById(productId);
                            cartService.updateCart(user, product, quantity);
                            System.out.println("Product Updated successfully!");
                    }

                    case 5 -> {
                        cartService.checkout(user, orderService);
                        System.out.println("Order Placed successfully!");
                    }

                    case 6 -> {
                        List<Order> userOrders = orderService.getOrdersByUser(user);

                        if (userOrders.isEmpty()) {
                            System.out.println("No orders found.");
                        } else {
                            productPrinter.printOrders(userOrders);
                        }
                    }

                    case 7 -> {
                        userReader.readUpdateUser(user);
                    }

                    case 8 -> {
                        userReader.readDeleteUser(user);
                        return; // exit after deletion
                    }

                    case 9 -> {
                        return;
                    }

                    default -> System.out.println("Invalid choice!");
                }
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    private void showSearchMenu() {
        while (true) {

            try {

                System.out.println("1. Search by Name");
                System.out.println("2. Search by Category");
                System.out.println("3. Search by Price");
                System.out.println("0. Exit");

                int searchChoice = Integer.parseInt(scanner.nextLine());

                switch (searchChoice) {

                    case 1 -> {
                        System.out.print("Enter name: ");
                        String name = scanner.nextLine();
                        productPrinter.printProducts(
                                productService.searchByName(name));
                    }

                    case 2 -> {
                        System.out.print("Enter category: ");
                        String category = scanner.nextLine();
                        productPrinter.printProducts(
                                productService.searchByCategory(category));
                    }

                    case 3 -> {
                        System.out.print("Enter min price: ");
                        double min = Double.parseDouble(scanner.nextLine());

                        System.out.print("Enter max price: ");
                        double max = Double.parseDouble(scanner.nextLine());

                        productPrinter.printProducts(
                                productService.searchByPriceRange(min, max));
                    }

                    case 0 -> {
                        return; // exit search menu
                    }

                    default -> System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid number entered. Please try again.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

            System.out.println(); // spacing
        }
    }
}
