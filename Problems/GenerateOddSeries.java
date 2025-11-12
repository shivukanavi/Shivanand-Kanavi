import java.util.Scanner;
public class GenerateOddSeries {
    
    public static void oddSeries(int a) {
        int count=a;
        
        if (a % 2 == 0) {
            count = a-1;
        } 
        for (int i = 1; i <= count; i++) {
            int oddNumber = 2 * i - 1;
            System.out.print(oddNumber);
            if (i < count) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
    
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.println("Output:");
        oddSeries(a);
        
        sc.close();
    }
}