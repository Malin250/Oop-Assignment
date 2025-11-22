package Alain25805;

import java.util.Scanner;
import java.time.LocalDate;

public class q10 {


    // Custom Exception
    class ShoppingDataException extends Exception {
        public ShoppingDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws ShoppingDataException {
            if (id <= 0) throw new ShoppingDataException("ID must be >0");
            if (createdDate == null || updatedDate == null) throw new ShoppingDataException("Dates cannot be null");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() { return id; }
        public LocalDate getCreatedDate() { return createdDate; }
        public LocalDate getUpdatedDate() { return updatedDate; }
    }

    // Store Class
    class Store extends Entity {
        private String storeName, address, email;

        public Store(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email) throws ShoppingDataException {
            super(id, createdDate, updatedDate);
            if (!email.contains("@")) throw new ShoppingDataException("Invalid email");
            this.storeName = storeName;
            this.address = address;
            this.email = email;
        }

        public String getStoreName() { return storeName; }
        public String getAddress() { return address; }
        public String getEmail() { return email; }
    }

    // Category Class
    class Category extends Store {
        private String categoryName, categoryCode;

        public Category(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email,
                        String categoryName, String categoryCode) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, address, email);
            if (categoryCode.length() < 3) throw new ShoppingDataException("Category code must be >=3 chars");
            this.categoryName = categoryName;
            this.categoryCode = categoryCode;
        }

        public String getCategoryName() { return categoryName; }
        public String getCategoryCode() { return categoryCode; }
    }

    // Product Class
    class Product extends Category {
        private String productName, productCode;
        private double price;

        public Product(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email,
                       String categoryName, String categoryCode, String productName, String productCode, double price) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode);
            if (price <= 0) throw new ShoppingDataException("Price must be >0");
            this.productName = productName;
            this.productCode = productCode;
            this.price = price;
        }

        public String getProductName() { return productName; }
        public String getProductCode() { return productCode; }
        public double getPrice() { return price; }
    }

    // Customer Class
    class Customer extends Product {
        private String customerName, contactNumber, address;

        public Customer(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String storeAddress, String email,
                        String categoryName, String categoryCode, String productName, String productCode, double price,
                        String customerName, String contactNumber, String address) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, storeAddress, email, categoryName, categoryCode, productName, productCode, price);
            if (customerName.isEmpty() || contactNumber.isEmpty() || address.isEmpty()) throw new ShoppingDataException("Invalid customer info");
            this.customerName = customerName;
            this.contactNumber = contactNumber;
            this.address = address;
        }

        public String getCustomerName() { return customerName; }
        public String getContactNumber() { return contactNumber; }
        public String getAddress() { return address; }
    }

    // Order Class
    class Order extends Customer {
        private LocalDate orderDate;
        private String orderId;

        public Order(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String storeAddress, String email,
                     String categoryName, String categoryCode, String productName, String productCode, double price,
                     String customerName, String contactNumber, String address,
                     LocalDate orderDate, String orderId) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, storeAddress, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, address);
            if (orderId.isEmpty() || orderDate == null) throw new ShoppingDataException("Invalid order info");
            this.orderDate = orderDate;
            this.orderId = orderId;
        }

        public LocalDate getOrderDate() { return orderDate; }
        public String getOrderId() { return orderId; }
    }

    // Payment Class
    class Payment extends Order {
        private String paymentMethod, paymentStatus;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String storeAddress, String email,
                       String categoryName, String categoryCode, String productName, String productCode, double price,
                       String customerName, String contactNumber, String address,
                       LocalDate orderDate, String orderId,
                       String paymentMethod, String paymentStatus) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, storeAddress, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, address, orderDate, orderId);
            if (paymentMethod.isEmpty() || paymentStatus.isEmpty()) throw new ShoppingDataException("Invalid payment info");
            this.paymentMethod = paymentMethod;
            this.paymentStatus = paymentStatus;
        }

        public String getPaymentMethod() { return paymentMethod; }
        public String getPaymentStatus() { return paymentStatus; }
    }

    // Shipping Class
    class Shipping extends Payment {
        private String shippingAddress;
        private double shippingCost;

        public Shipping(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String storeAddress, String email,
                        String categoryName, String categoryCode, String productName, String productCode, double price,
                        String customerName, String contactNumber, String address,
                        LocalDate orderDate, String orderId,
                        String paymentMethod, String paymentStatus,
                        String shippingAddress, double shippingCost) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, storeAddress, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, address, orderDate, orderId, paymentMethod, paymentStatus);
            if (shippingCost < 0) throw new ShoppingDataException("Shipping cost cannot be negative");
            this.shippingAddress = shippingAddress;
            this.shippingCost = shippingCost;
        }

        public String getShippingAddress() { return shippingAddress; }
        public double getShippingCost() { return shippingCost; }
    }

    // Invoice Class
    class Invoice extends Shipping {
        private double totalAmount;

        public Invoice(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String storeAddress, String email,
                       String categoryName, String categoryCode, String productName, String productCode, double price,
                       String customerName, String contactNumber, String address,
                       LocalDate orderDate, String orderId,
                       String paymentMethod, String paymentStatus,
                       String shippingAddress, double shippingCost) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, storeAddress, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, address, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost);
            this.totalAmount = getPrice() + getShippingCost();
        }

        public double getTotalAmount() { return totalAmount; }
    }

    // Final OrderRecord Class
    final class OrderRecord extends Invoice {
        public OrderRecord(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String storeAddress, String email,
                           String categoryName, String categoryCode, String productName, String productCode, double price,
                           String customerName, String contactNumber, String address,
                           LocalDate orderDate, String orderId,
                           String paymentMethod, String paymentStatus,
                           String shippingAddress, double shippingCost) throws ShoppingDataException {
            super(id, createdDate, updatedDate, storeName, storeAddress, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, address, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost);
        }

        public void calculateTotalAmount() {
            System.out.println("202501234: ===== ONLINE SHOPPING RECORD =====");
            System.out.println("Customer: " + getCustomerName() + ", Contact: " + getContactNumber());
            System.out.println("Product: " + getProductName() + " (" + getProductCode() + "), Price: " + getPrice());
            System.out.println("Shipping Address: " + getShippingAddress() + ", Shipping Cost: " + getShippingCost());
            System.out.println("Payment Method: " + getPaymentMethod() + ", Status: " + getPaymentStatus());
            System.out.println("Order ID: " + getOrderId() + ", Order Date: " + getOrderDate());
            System.out.println("Total Amount: " + getTotalAmount());
        }
    }

    // Main Class
    public class Main {
        public void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            try {
                System.out.println("Enter Store Name:");
                String storeName = sc.nextLine();
                System.out.println("Enter Store Address:");
                String storeAddress = sc.nextLine();
                System.out.println("Enter Store Email:");
                String email = sc.nextLine();

                System.out.println("Enter Category Name:");
                String categoryName = sc.nextLine();
                System.out.println("Enter Category Code (≥3 chars):");
                String categoryCode = sc.nextLine();

                System.out.println("Enter Product Name:");
                String productName = sc.nextLine();
                System.out.println("Enter Product Code:");
                String productCode = sc.nextLine();
                System.out.println("Enter Product Price:");
                double price = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Customer Name:");
                String customerName = sc.nextLine();
                System.out.println("Enter Customer Contact Number:");
                String contactNumber = sc.nextLine();
                System.out.println("Enter Customer Address:");
                String customerAddress = sc.nextLine();

                System.out.println("Enter Order Date (YYYY-MM-DD):");
                LocalDate orderDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Order ID:");
                String orderId = sc.nextLine();

                System.out.println("Enter Payment Method:");
                String paymentMethod = sc.nextLine();
                System.out.println("Enter Payment Status:");
                String paymentStatus = sc.nextLine();

                System.out.println("Enter Shipping Address:");
                String shippingAddress = sc.nextLine();
                System.out.println("Enter Shipping Cost:");
                double shippingCost = sc.nextDouble();

                OrderRecord record = new OrderRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        storeName, storeAddress, email,
                        categoryName, categoryCode,
                        productName, productCode, price,
                        customerName, contactNumber, customerAddress,
                        orderDate, orderId,
                        paymentMethod, paymentStatus,
                        shippingAddress, shippingCost
                );

                record.calculateTotalAmount();

            } catch (ShoppingDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check your entries.");
            }
        }
    }

}
