
import java.util.Scanner;

class ReverseNumber{
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int temp=num;
        int rev=0;
        while(num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num/=10;

        }
        System.out.println("reverse of a number is:"+rev);
        if(temp==rev){
            System.out.println(temp+" is palindrome");
        }
    }
}