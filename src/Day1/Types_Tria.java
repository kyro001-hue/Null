package Day1;
import java.util.*;

public class Types_Tria {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Length of First Side: ");
        int len1 = sc.nextInt();

        System.out.println("Enter Length of Second Side: ");
        int len2 = sc.nextInt();

        System.out.println("Enter Length of Third Side: ");
        int len3 = sc.nextInt();

        // Step 1: Check if triangle is possible
        if (len1 + len2 > len3 && len2 + len3 > len1 && len3 + len1 > len2) {

            System.out.println("It is a Triangle");

            // Step 2: Check type of triangle
            if (len1 == len2 && len2 == len3) {
                System.out.println("Triangle is Equilateral");
            }
            else if ( (len1 == len2 && len2 != len3) ||
                    (len2 == len3 && len1 != len2) ||
                    (len1 == len3 && len1 != len2)) {
                System.out.println("Triangle is Isosceles");
            }
            else {
                System.out.println("Triangle is Scalene");
            }
        }
        else {
            System.out.println("Not a Triangle");
        }
    }
}
