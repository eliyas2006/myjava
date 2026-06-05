import java.util.Scanner;
public class sumOfNatural {
    public static void main(String[] args){
        Scanner num=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=num.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=i;
        }
        System.out.println("The sum of natural numbers is: "+sum);

    }
}
