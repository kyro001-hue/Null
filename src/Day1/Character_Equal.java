package Day1;
import java.util.*;
public class Character_Equal {
    public static void main (String[] args){
        Scanner meme = new Scanner(System.in);
        System.out.println("Enter your first character: ");
        char char1 = meme.next().charAt(0);
        System.out.println("Enter your second character: ");
        char char2 = meme.next().charAt(0);
        if (char1 == char2){
            System.out.println("EQUAL");
        }
        else{
            System.out.println("NOT EQUAL");
        }

    }
}

