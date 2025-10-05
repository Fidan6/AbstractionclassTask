public class Product {
    String name;
    double price;

    //constructor

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }


    abstract void displayinfo();

    public void applydiscount(double percent){
        price = price - (price * percent / 100);

    }



}
