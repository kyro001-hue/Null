import java.util.*;

public class odd_Eve {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        for (int i = A; i <= B; i++) {
            if (i % 2 != 0) {
                oddCount++;
                System.out.print(i + " ");
            }
        }
        for (int i = B; i >= A; i--) {
            if (i % 2 == 0) {
                evenCount++;
                System.out.print(i + " ");
            }
        }
    }
}
