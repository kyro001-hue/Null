package Day1;
import java.util.*;
public class length_tria {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of First Side: ");
        int len1 = sc.nextInt();
        System.out.println("Enter Length of Second Side: ");
        int len2 = sc.nextInt();
        System.out.println("Enter Length of Third Side: ");
        int len3 = sc.nextInt();
        if(len1 + len2 > len3 && len2 + len3 > len1 && len3 + len1 > len2)
        {
            System.out.println("It is a Triangle");

        }
        else {
            System.out.println("Not a Triangle");
        }
    }
}
