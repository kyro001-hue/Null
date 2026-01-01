package Day1;
import java.util.*;
public class UPC_LC_DIG {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your Value: ");
        char Char = sc.next().charAt(0);
        if (Char >= 'a' && Char <= 'z')

        {
            System.out.println("Lowercase");
        }
        else if (Char >= 'A' && Char <= 'Z')
        {
            System.out.println("Uppercase");
        }
        else if ( Char >= '0' && Char<= '9')
        {
            System.out.println("Digit");
        }
        else {
            System.out.println("Invalid Output");
        }
    }
}
