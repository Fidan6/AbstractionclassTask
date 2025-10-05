//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        book book= new book("John Doe","java programming",51);
        Electronic phone=new Electronic("Samsung","Smartphone",1245);

        System.out.println("Before discount");
        book.displayinfo();
        phone.displayinfo();


        book.applydiscount(15);
        phone.applydiscount(20);

        System.out.println("After discount");
        book.displayinfo();
        phone.displayinfo();
    }
}