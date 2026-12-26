package Java_Code.Chapter1_Prac_Set;
import java.util.Scanner;

public class ques4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Kilometer: ");
        float km = sc.nextFloat();
        float miles = km*0.621f;
        System.out.println("Kilometer into Miles: "+miles);
        sc.close();
    }
}
