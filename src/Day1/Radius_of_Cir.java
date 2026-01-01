package Day1;
import java.util.*;
public class Radius_of_Cir {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the diameter of circle: ");
        int diameter = sc.nextInt();
        int radius = diameter/2;
        System.out.println("So the Radius of Circle is: "+ radius);
        double pi = Math.PI;
        double circum = 2*pi*radius;
        System.out.println("So the Circumference of Circle is: "+ circum);
        double area = pi*radius*radius;
        System.out.println("So the Area of Circle is: "+ area);





    }
}
