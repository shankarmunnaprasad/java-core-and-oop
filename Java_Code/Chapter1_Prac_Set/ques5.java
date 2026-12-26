package Java_Code.Chapter1_Prac_Set;
import java.util.Scanner;

public class ques5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        boolean b = sc.hasNextInt();
        System.out.println(b);
        sc.close();
    }
}
