//Write Program to chekc teh given numnber is even or odd
import java.util.Scanner;
class EvenOdd{
    public static void main(String[]arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the numbetr: ");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("Nuber is even");
        }
        else{
            System.out.println("Number is odd");
        }

    }
}