package Day2;
import java.util.*;
public class accept_6_int {
public static void main (String [] args){
    Scanner haha = new Scanner (System.in);
    System.out.println("Enter First Number: ");
    int hh1 = haha.nextInt();
    System.out.println("Enter Second Number: ");
    int mm1 = haha.nextInt();
    System.out.println("Enter Third Number: ");
    int ss1 = haha.nextInt();
    System.out.println("Enter Fourth Number: ");
    int hh2 = haha.nextInt();
    System.out.println("Enter Fifth Number: ");
    int mm2 = haha.nextInt();
    System.out.println("Enter Sixth Number: ");
    int ss2 = haha.nextInt();
System.out.println(hh1 + " " + mm1 + " "+ ss1);
System.out.println(hh2 + " " + mm2 + " "+ ss2);
   int time1 = (hh1*3600 + mm1*60 + ss1);
   int time2 = (hh2*3600 + mm2*60 + ss2);
   int diff = time2-time1;
    int hh = diff / 3600;
    diff = diff % 3600;

    int mm = diff / 60;
    int ss = diff % 60;
   System.out.println("The time is :" + hh + " " + mm +" " + ss);





}
}
