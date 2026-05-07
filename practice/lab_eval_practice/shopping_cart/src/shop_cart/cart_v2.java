package shop_cart;
import java.util.ArrayList;
import java.util.Scanner;


class Product{
    private String name;
    private double price;
    private int id;
    private int qty;

    Product(String name,double price,int id,int qty){d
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
    ArrayList<Product> cart = new ArrayList<>();


    public void list(){
        
    }
    public void makeList(){
        Product a = new Product("Apple",0.50,1,5);
        list.add(a);
        list.add(new Product("Banana",0.70,2,3));
        list.add(new Product("Coconut",1.00,3,20));
        list.add(new Product("Detergent",1.50,4,40));
        list.add(new Product("Engine_Oil",2.25,5,100));
    }
    public void disp(){
        for(Product i:list){
            System.out.println("name:"+i.getname()+" price:"+i.getprice()+" id:"+i.getid()+" qty:"+i.getqty());
        }
    }
    public void addItem(int id,int qty){
        for(Product j:list){
            if(j.getid()==id){
                Product x=j;
                x.setqty(qty);
                cart.add(x);
            }
            
        }
    }
    public void updateItem(int id,int qty){
        for(Product k:cart){
            if(k.getid()==id){
                if(qty==0){
                    cart.remove(k.getid()-1);
                }
                else{
                    k.setqty(qty);
                }
            }
        }
    }
    public void dispCart(){
        for(Product i:cart){
            System.out.println("name:"+i.getname()+" price:"+i.getprice()+" id:"+i.getid()+" qty:"+i.getqty());
            System.out.println("Subtotal="+i.getqty()*i.getprice());
        }

    }
    public void finalBill(){
        double total=0;
        for(Product i:cart){
            double subtotal=0;
            System.out.println("name:"+i.getname()+" price:"+i.getprice()+" id:"+i.getid()+" qty:"+i.getqty());
            System.out.println(subtotal=i.getqty()*i.getprice());
            total+=subtotal;
        }
        double tax=0.06*total;
        System.out.println("The Final Bill(inclusive of tax):"+tax+total);
    }
}




public class cart_v2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        cart.list();
        cart.makeList();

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
                
            }
        }
        




        sc.close();
    }
}
