import java.util.Scanner;

public class Main7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a number:");
        int a = sc.nextInt();
        int count = 0;

        if(a==0){
            count = 1;
        }
        while(a != 0){
            count++;
            a=a/10;
        }
        System.out.println(count);
    }
}
