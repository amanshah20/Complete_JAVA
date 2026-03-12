//write a program to print the number 1 to 10 using the while loop.
/*import java.util.Scanner;
class Nnumber{
public static void main(String[]args){
    int i=1;
    while(i<=10){
        System.out.println(i);
        i=i+1;
    }
}
}
*/
//----------------------------------------------------------------
//Write a program to print the number 1 to n take the n value from the user using the while loop
/*import java.util.Scanner;
class Nnumber{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value: ");
        int n=sc.nextInt();
        int i=1;
        while(i<=n){
            System.out.println(i);
            i=i+1;

        }
    }
}*/
//----------------------------------------------------------------------------------
//Write a program to find the sum of N number
import java.util.Scanner;
class Nnumber{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the N value: ");
        int N=sc.nextInt();
        int i=0;
        int sum=0;
        while(i<=N){
            sum=sum+i;
            i=i+1;
        }
        System.out.println("The sum is: "+sum);
    }
}