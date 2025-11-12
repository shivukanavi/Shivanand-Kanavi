import java.util.Scanner;
public class Calculator{
      public double calculate (double a, double b,String Operater)throws Exception{
        double result=0.0;
        switch(Operater){
            case "+":
            result=a+b;
            break;
            case "-":
            result=a-b;
            break;
            case "*":
            result=a*b;
            break;
            case "/":
              result=a/b;
              break;
            }
            return result;
          
        }

    public static void main(String args[]) throws Exception{
       Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        double a=sc.nextDouble();
        System.out.println("Enter b:");
        double b=sc.nextDouble();
   
        sc.nextLine();
        System.out.println("Enter Operator:");
        String operater=sc.next();
        Calculator calc=new Calculator();
        double res=calc.calculate(a,b,operater);
        System.out.println("Result="+ res);
sc.close();
    }

}