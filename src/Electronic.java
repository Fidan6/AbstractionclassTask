public class Electronic extends Product{

    String brand;

    public Electronic(String brand,String name,double price) {
        super(name, price);
        this.brand = brand;
    }

    @Override
    void displayinfo() {
        System.out.println("Electronic" +name);
        System.out.println("Brand" + brand);
        System.out.println("price" + price);
    }
}
