//Write a program to create single calculator with operation adition,multiplication,division,substraction?
/*import java.util.Scanner;
class Calculator{
    public static void main(String[]arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter the second number: ");
        int num2=sc.nextInt();
        System.out.println("Enter the Choice: 1-> Add 2-> Subtract 3-> Multiply 4-> Divide:");
        int ch=sc.nextInt();
        if(ch==1){
            System.out.println("Addition is: "+(num1+num2));
        }
        else if(ch==2){
            System.out.println("Subraction is: "+(num1-num2));
        }
        else if(ch==3){
            System.out.println("Multiplication is: "+(num1*num2));
        }
        else if(ch==4){
            System.out.println("Division is: "+(num1/num2));
        }
        else{
            System.out.println("Operation not found");
        }

    }
}*/

//Write a program to create the simple calculator using the Switch case 
import java.util.Scanner;
class Calculator{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter the second number: ");
        int num2=sc.nextInt();
        System.out.println("Enter the choice 1->Add 2->Multiply 3->Subtract 4->division: ");
        int ch=sc.nextInt();
        switch(ch){
            case 1:
                System.out.println("addition is: "+(num1+num2));
            break;
            case 2:
                System.out.println("Multiply is: "+(num1*num2));
            break;
            case 3:
                System.out.println("Subtract is: "+(num1-num2));
            break;
            case 4:
                System.out.println("division is: "+(num1/num2));
            break;
            default:
                System.out.println("Invalid operation!");
        }
    }
} 