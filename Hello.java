import java.util.Scanner;
class Hello{
    public static void main(String[] args){
        System.out.println("Hello World");
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the length");
        int l=sc.nextInt();
        System.out.println("Enter the breath");
        int b=sc.nextInt();
        int Area=l*b;
        System.out.println("the Area is:"+Area);

    }
}