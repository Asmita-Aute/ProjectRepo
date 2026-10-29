import java.util.Scanner;

//Product Class
class Product {
    String name;
    double price;
    int quantity;

    //Constructor 1- Default Constructor
    Product() {
        this.name = "Denim Jeans";
        this.price =500;
        this.quantity = 1;
    }

    //Constructor 2- Name Only
    Product(String name) {
        this.name = name;
        this.price = 500;
        this.quantity = 1;
    }

    //Constructor 3- Full Details
    Product(String name,double price,int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotalAmount() {
        return price*quantity;

    }
}

//Main Class to be implemented for Order Processing
public class ECommerceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("*****E-COMMERCE ORDER PROCESSING*****");
        System.out.println("Enter number of Products to be Order:");
        int n = sc.nextInt();
        sc.nextLine(); //Consume newline

        Product[] products = new Product[n];

        //Input Product Details
        for (int i=0;i<n;i++) {
            System.out.println("\nEnter details for Product"+(i+1));
            System.out.println("Product Name:");
            String name = sc.nextLine();

            System.out.println("Product Price:");
            double price = sc.nextDouble();

            System.out.println("Product Quantity:");
            int quantity = sc.nextInt();
            sc.nextLine(); //Consume newline
            
            products[i] = new Product(name,price,quantity);
        
        }

        //Calculate Total Amount
        double subTotal = 0;   
        for(Product product:products) {
            subTotal += product.getTotalAmount();
        }
        
        double discount = 0;
        if(subTotal>1000 && subTotal<=2000) {
            discount = subTotal*0.05; //5% discount
        } 
        else if(subTotal>2000) {
            discount = subTotal*0.1; //10% discount
        }
 
         double totalAmount = subTotal - discount;

         //Display Order Invoice
         System.out.println("\n*****ORDER INVOICE*****");
         System.out.printf("%-20s %-10s %-10s %-10s\n", "Product", "Price", "Qty", "Total");
            for (Product p : products) {
                System.out.printf("%-20s %-10.2f %-10d %-10.2f\n", p.name, p.price, p.quantity, p.getTotalAmount());
            }

        System.out.println("---------------------------------------------");
        System.out.println("Subtotal: $" + subTotal);
        System.out.println("Discount: $" + discount);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("Thank you for your order!");
        System.out.println("***************************************");

        sc.close(); //Close Scanner
    }
}