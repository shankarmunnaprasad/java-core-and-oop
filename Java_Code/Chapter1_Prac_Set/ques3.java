package Java_Code.Chapter1_Prac_Set;
import java.util.Scanner;

public class ques3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello "+name+", have a good day");
        sc.close();
    }
}
