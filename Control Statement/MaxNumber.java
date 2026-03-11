//Write a program to find the max between two number
import java.util.Scanner;
class MaxNumber{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter the second Number: ");
        int num2=sc.nextInt();
        if(num1>num2){
            System.out.println("The first number is greater!");
        }
        else{
            System.out.println("The second number is greater!");
        }
    }

}