import java.util.*;
public class Fibo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Nth term:");
        int n = input.nextInt();
        int a = 0;
        int b = 1;
        int count = 2;

        // new line of code
        
        while(count <= n){
            int temp = b;
            b = b + a;
            a = temp;
            count++;
        }
        System.out.println("The "+ n +"th Fibonacci term is " + b);
    }
}
