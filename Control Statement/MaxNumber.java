//1.Write a program to find the max between two number
/*import java.util.Scanner;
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
*/

// 2.Find the max number between the three number

import  java.util.Scanner;
class MaxNumber{
    public static void main(String []args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Entre the first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter the second number: ");
        int num2=sc.nextInt();
        System.out.println("Enter the third number: ");
        int num3=sc.nextInt();
        if(num1>num2 && num1>num2){
        System.out.println("first number is greater!");
        }
        else if(num2>num1 && num2>num3){
            System.out.println("second number is greater!");
        }
        else {
            System.out.println("The Third number is greater");
        }
    }

}
