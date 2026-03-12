//Write a program to check the given number is positive negative or Zero
import java.util.Scanner;
class NumberCheck{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num1=sc.nextInt();
        if(num1>0){
            System.out.println("The number is positive!");
        }
        else if(num1<0){
            System.out.println("The number is negative!");
        }
        else{
            System.out.println("The number is zero");
        }
    }
}