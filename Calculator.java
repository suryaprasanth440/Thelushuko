
import java.util.Scanner;

class Calculator{
    public static void main(String[] args){
        System.out.println("Enter operator");
        Scanner sc=new Scanner(System.in);
        String operator=sc.nextLine();
        System.out.println("Enter values");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int result;
        switch(operator){
            case "+": result=a+b; System.out.println("using addition: "+result); break;
            case "-": if(a>b)result=a-b; else result=b-a; System.out.println("using subtraction: "+result); break;
            case "*": result=a*b; System.out.println("using multiplication: "+result); break;
            case "/": if(b!=0)
                         result=(int)(a/b);
                       else {
                        result=0;
                       System.out.println("division is not possible"); 
                       }
                       System.out.println("using division: "+result); 
                       break;
            default: System.out.println("please enter valid operator");
        }


    }

}
