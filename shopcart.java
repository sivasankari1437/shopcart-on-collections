package lastday;
import java.util.*;
class Product {
    int id;
    String name;
    double price;
    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
class Shop {
    HashMap<Integer, Product> product = new HashMap<>();
    HashMap<Integer, Integer> cart = new HashMap<>();
    public void addproduct(Scanner scanner) {
        System.out.println("Enter id");
        int id = scanner.nextInt();
        if(product.containsKey(id))
        {
        	System.out.println("id is already in use");
        }
        else {
        System.out.println("Enter product name");
        String name = scanner.next();
        System.out.println("Enter price");
        double amount = scanner.nextDouble();
        product.put(id, new Product(id, name, amount));
        System.out.println("Product added in list");
        }
    }
    public void displayproduct() {
        if (product.isEmpty()) {
            System.out.println("There is nothing in list");
        } else {
            for (Product i : product.values()) {
                System.out.println(i.id + "  " + i.name + "  " + i.price);
            }
        }
    }
    public void addtocart(Scanner scanner) {
        System.out.println("Enter product id:");
        int id1 = scanner.nextInt();
        if (product.containsKey(id1)) {
            System.out.println("Enter quantity:");
            int q = scanner.nextInt();
            cart.put(id1, cart.getOrDefault(id1, 0) + q);
            System.out.println("Added to cart");
        } else {
            System.out.println("Invalid id");
        }
    }
    public void removecart(Scanner scanner) {
        System.out.println("Enter id:");
        int id2 = scanner.nextInt();
        if (cart.containsKey(id2)) {
            cart.remove(id2);
            System.out.println("Removed from cart");
        } else {
            System.out.println("Id is not in cart");
        }
    }
    public void viewcart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }
        else
        {
        	for(int i: cart.keySet())
        	{
        		Product p=product.get(i);
        		int q=cart.get(i);
        		double subtotal=q*p.price;
        		System.out.println(p.id+" "+p.name+"  "+q+" "+subtotal);
        	}
        }
    }
    public void totalbill()
    {
    	 if (cart.isEmpty()) {
             System.out.println("Cart is empty");
             return;
         }
         else
         {
        	 double total=0;
         	for(int i: cart.keySet())
         	{
         		Product p=product.get(i);
         		int q=cart.get(i);
         		double subtotal=q*p.price;
         		total+=subtotal;
         		System.out.println(p.id+" "+p.name+"  "+q+" ");
         		System.out.println(total);
         	}
         }
    }
}
public class Mini {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shop shop = new Shop();   
        int choice;
        do {
            System.out.println("\n1 Add Product");
            System.out.println("2 View Products");
            System.out.println("3 Add to Cart");
            System.out.println("4 Remove from Cart");
            System.out.println("5 View Cart");
            System.out.println("6 Total Bill");
            System.out.println("7 Exit");

            System.out.print("Choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    shop.addproduct(scanner);
                    break;
                case 2:
                    shop.displayproduct();
                    break;
                case 3:
                    shop.addtocart(scanner);
                    break;
                case 4:
                    shop.removecart(scanner);
                    break;
                case 5:
                    shop.viewcart();
                    break;
                case 6:
                    shop.totalbill();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 7);
    }}