//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(1,3);

        System.out.println(r1);
        System.out.println("Area: " + r1.area());
        System.out.println("Perimeter: " + r1.perimeter());
        System.out.println();
        Book b1 = new Book("lol", "ahhh", 2000);
        System.out.println(b1);
        System.out.println("Book: " + b1.toString());
        System.out.println();
    }
}
