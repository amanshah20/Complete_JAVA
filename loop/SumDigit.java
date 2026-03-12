//Write a progre to print the sum of the given digit
import java.util.Scanner;
class SumDigit{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Digit: ");
        int num=sc.nextInt();
        int sum=0;
        while(num>0){
            sum=sum+num%10;
            num=num/10;
        }
        System.out.println("the sum of digit: "+sum);
    }
}