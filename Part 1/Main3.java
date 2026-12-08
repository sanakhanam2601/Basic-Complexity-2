import java.util.Scanner;
public class Main3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a=sc.nextInt();
        if(a>0){
            System.out.println("The given number is positive.");
        }
        else if(a<0){
            System.out.println("The given number is negative.");
        }
        else{
            System.out.println("The given number is zero.");
        }
    }
}

