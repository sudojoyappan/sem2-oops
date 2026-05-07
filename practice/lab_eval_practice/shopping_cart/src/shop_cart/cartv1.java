package shop_cart;

import java.util.ArrayList;
import java.util.Scanner;

class Product{

    private String name;
    private double price;
    private int id;
    private int qty;

    public Product(String name,double price,int id, int qty){
        this.name=name;
        this.price=price;
        this.id=id;
        this.qty=qty;
    }

    public String getname(){
        return name;
    }
    public double getprice(){
        return price;
    }
    public int getid(){
        return id;
    }
    public int getqty(){
        return qty;
    }
    
    public void setqty(int qty){
        this.qty=qty;
    }
}

class ShoppingCart{
    ArrayList<Product> list = new ArrayList<>();
    ArrayList<Product> catalog = new ArrayList<>();
    public void list(){
        
    }
    public void makeCatalog(){
        Product a = new Product("Apple",0.50,1,5);
        catalog.add(a);
        catalog.add(new Product("Banana",0.70,2,3));
        catalog.add(new Product("Coconut",1.00,3,20));
        catalog.add(new Product("Detergent",1.50,4,40));
        catalog.add(new Product("Engine_Oil",2.25,5,100));
    }
    public void disp(){
        for(Product i:catalog){
            System.out.println("Name:"+i.getname()+"Price:"+i.getprice()+"ID:"+i.getid()+"Quantity"+i.getqty());
        }
    }
    public void addItem(int i,int qty){
        for(Product j: catalog){
            Product item=j;
            if(item.getid()==i){
                item.setqty(qty);
                list.add(item);
                

            }
        }

    }
    public void dispCart(){
        for(Product i:list){

            System.out.println("Name:"+i.getname()+"Price:"+i.getprice()+"ID:"+i.getid()+"Quantity"+i.getqty());
            System.out.println("Subtotal:"+i.getqty()*i.getprice());
        }
    }
    public void updateItem(int id,int qty){
        for(Product i:list){
            if(i.getid()==id){
                if(qty==0){
                    list.remove(i);
                }
                else{
                    i.setqty(qty);

                }
            
            }
        }
    }
    public void finalBill(){
        double total=0;
        for(Product i:list){
            System.out.println("Name:"+i.getname()+"Price:"+i.getprice()+"ID:"+i.getid()+"Quantity"+i.getqty());
            System.out.println("Subtotal:"+i.getqty()*i.getprice());
            total+=i.getqty()*i.getprice();
        }
        double tax=0.06*total;
        System.out.println("Total:"+total);
        System.out.println("Total(inclusive of tax):"+total+tax);
    }

}



public class cartv1 {
    public static void main (String[] args) {
        ShoppingCart shop = new ShoppingCart();
        shop.makeCatalog();
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Please select an option from the following:");

        System.out.println("1. View Available Products");
        System.out.println("2. Add Item to Cart");
        System.out.println("3. View Cart & Subtotal");
        System.out.println("4. Remove Item/Update Quantity");
        System.out.println("5. Checkout & Exit");

        System.out.println("Enter Choice:");
        int ch = sc.nextInt();
        while(true){
            if(ch==1){
                shop.disp();
            }
            else if(ch==2){
                System.out.println("Enter Item ID you want to add to shopping cart:");
                int item_id=sc.nextInt();
                System.out.println("Enter qty you want to add to shopping cart:");
                int qty=sc.nextInt();
                
            }
            else if(ch==3){

            }
            else if(ch==4){

            }
            else if(ch==5){

            }
            else{
                System.out.println("Invalid Choice.");
                break;
            }
        }
    }
}


