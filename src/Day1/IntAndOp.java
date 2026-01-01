package Day1;
import java.util.*;
public class IntAndOp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter Second Number: ");
        int num2 = sc.nextInt();
        System.out.println("Choose the Operator: ");
        char Operator = sc.next().charAt(0);
        if (Operator == '+')
        {
            System.out.println(num1 + num2);
        }
        else if ( Operator == '-')
        {
            System.out.println(num1 - num2);
        }
        else if (Operator == '*')
        {
            System.out.println(num1 * num2);
        }
        else if (Operator == '/')
        {
            System.out.println(num1 / num2);
        }
        else
        {
            System.out.println(num1 % num2);
        }




    }

}
