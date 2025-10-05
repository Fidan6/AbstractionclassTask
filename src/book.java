 public class book extends Product {
    String author;

     public book(String author,String name,double price) {
         super(name, price);
         this.author = author;
     }

     @Override
     void displayinfo() {
         System.out.println("Electronic" +name);
         System.out.println("price" + price);
     }
 }
