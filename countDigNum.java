import java.util.Scanner;
public class countDigNum {
    public static void main(String[] args){
        Scanner num=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = num.nextInt();
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        
        System.out.println("The number of digits in number is: "+count);
    }
    }
}





