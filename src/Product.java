
public class Product {
    @Override
    public String toString(){
        return "ID: " +id+", Name: "+name+", Category: "+category+", Price: "+price;
    }

    private int id;
    private String name;
    private String category;
    private double price;


    public String getname(){
        return name;
    }
    public String getcategory(){
        return category;
    }
    public double getprice(){
        return price;
    }


    public void setname(String name){
        this.name=name;
    }
    public void setcategory(String category){
        this.category= category;
    }
    public void setprice(double sasalele){
        price=sasalele;
    }


    public Product(){
        id= idgeneretor;
        idgeneretor++;
    }
    public Product(String name, String category, double price){
        this.name=name;
        this.category=category;
        this.price=price;
        id= idgeneretor;
        idgeneretor++;
    }

    private static int idgeneretor =1;
}