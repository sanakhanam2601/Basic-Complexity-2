import java.util.Scanner;
public class Main5 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = sc.nextInt();
        int Sum = 0;
        for(int i=0;i<=a;i++){
            Sum=Sum+i;
        }
        System.out.println(Sum);
    }
}
