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