public class Main{
    public static void main(String[] args) {
        Product[] products=new Product[5];

        products[0] = new Product();
        products[0].setname("apple");
        products[0].setcategory("food");
        products[0].setprice(999);

        products[1] = new Product("chair", "furniture", 25000);

        products[2] = new Product();
        products[2].setname("sofa");
        products[2].setcategory("furniture");
        products[2].setprice(199999);

        products[3] = new Product("gun", "artillery", 1);

        products[4] = new Product("Iphone", "Tech", 1000000);

        for (int i = 0; i < 5; i++) {
            System.out.println(products[i]);

        }





    }
}