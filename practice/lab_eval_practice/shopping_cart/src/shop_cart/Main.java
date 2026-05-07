package shop_cart;
import java.util.ArrayList;
import java.util.Scanner;
class product2{
    private String name;
    private double price;
    private int id;
    private int quantity;
    public product2(String name,double price,int id,int quantity){
        this.name = name;
        this.price = price;
        this.id = id;
        this.quantity=quantity;
        }
    public String getname(){
        return name;
    }
    public double getprice() {
        return price;
    }
    public int getid() {
        return id;
    }
    public int getquantity(){
        return quantity;
    }
    public void setQuantity(int qty){
        this.quantity=qty;
    }
}

class shopingCart{
    product2st<product> items = new ArrayList<>();

    public void product2em(product p){
        items.add(p);
    }
    public void viewCart(){
        int size = items.size();
        double currentTotal = 0;
        product2or(product i: items){
            System.out.println(i.getname()+" X " + i.getquantity() +" @ " + " $ " + i.getprice() + " = " + (i.getprice()*i.getquantity()));
            currentTotal += (i.getprice()*i.getquantity());
        }
        System.out.println("The current total is: " + currentTotal);
    }
    public void removeItem(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getid() == id) {
                items.remove(i);
                break;
            }
        }
    }

    public void updateItems(int id , int qty) {
        product2or(product i : items){
            if(i.getid() == id){
                i.setQuantity(qty);
                break;
            }
        }
    }
    public void finalBill(){
        int size = items.size();
        double currentTotal = 0;
        product2or(product i: items){
            System.out.println(i.getname()+" X " + i.getquantity() +" @ " + " $ " + i.getprice() + " = " + (i.getprice()*i.getquantity()));
            currentTotal += (i.getprice()*i.getquantity());
        }
        double tax = currentTotal * 0.06;
        System.out.println("The current total is: " + currentTotal);
        System.out.println("The Tax is: " + tax);
        System.out.println("The Final total is: " + (currentTotal+tax));
        System.out.println("Thank You for shopping with us!");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        shopingCart shop = new shopingCart();
        product2st<product> prod = new ArrayList<>();
        int choice;
        do {
            System.out.println("Welcome to the Billing System:");
            System.out.println("--------------------------------");
            System.out.println("1.Add items to the warehouse:");
            System.out.println("2.Add items to the shopping cart:");
            System.out.println("3.Veiw the cart and subtotal:");
            System.out.println("4.Remove item");
            System.out.println("5.Update item quantity:");
            System.out.println("6.Checkout");
            System.out.println("Please Enter you choice:");
            choice = scn.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Total no of products:");
                    int items = scn.nextInt();
                    for (int i = 0; i < items; i++) {
                        System.out.println("Product name:");
                        scn.nextLine();
                        String name = scn.nextLine();
                        System.out.println("Product Price:");
                        double price = scn.nextDouble();
                        System.out.println("Product id");
                        int id = scn.nextInt();
                        System.out.println("Product quantity:");
                        int qty = scn.nextInt();
                        prod.add(product2ew product(name, price, id, qty));
                    }
                    break;
                case 2:
                    System.out.println("Total no of products:");
                    int ite = scn.nextInt();
                    for (int i = 0; i < ite; i++) {
                        System.out.println("Product name:");
                        scn.nextLine();
                        String name = scn.nextLine();
                        System.out.println("Product Price:");
                        double price = scn.nextDouble();
                        System.out.println("Product id");
                        int id = scn.nextInt();
                        System.out.println("Product quantity:");
                        int qty = scn.nextInt();
                        shop.additem(product2ew product(name, price, id, qty));
                    }
                    break;
                case 3:
                    shop.viewCart();
                    break;
                case 4:
                    System.out.println("Enter the product Id:");
                    int id = scn.nextInt();
                    shop.removeItem(id);
                    break;
                case 5:
                    System.out.println("Enter the product Id:");
                    int newId = scn.nextInt();
                    System.out.println("Enter the new qty:");
                    int newQty = scn.nextInt();
                    shop.updateItems(newId,newQty);
                    break;
                case 6:
                    shop.finalBill();
                    break;
            }
        } while (choice != 6);
        scn.close();
    }
}