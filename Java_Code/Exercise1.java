package Java_Code;
import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {
        System.out.print("Enter 5 subjects marks: ");
        Scanner sc = new Scanner(System.in);
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int s4 = sc.nextInt();
        int s5 = sc.nextInt();
        System.out.print("Enter full marks of each subject: ");
        int full_marks = sc.nextInt();
        int total_marks = s1+s2+s3+s4+s5;
        float perc = (total_marks*100.0f/(5*full_marks));
        System.out.println("Percentage: "+perc);
    }
}
