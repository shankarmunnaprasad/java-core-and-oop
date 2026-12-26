package Java_Code.Chapter1_Prac_Set;
import java.util.Scanner;

public class ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 3 subjects marks: ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int sum = s1+s2+s3;
        float cgpa = (sum*10.0f)/300;
        System.out.println("CGPA: "+cgpa);
        sc.close();
    }
}
