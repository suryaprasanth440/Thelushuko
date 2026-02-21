class SumOfDigits{
    public static void main(String[] args) {
        int res=sumOfDigits(12345);
        System.out.println("sum of digits is:"+res);
        System.out.println("---------using recursion-------");
        int res2=rec(7891234);
        System.out.println(res2);
    }
    public static int sumOfDigits(int n){
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum=sum+digit;
            n=n/10;
        }
        return sum;
       
    }
    public static int rec(int num){
        if(num==0){
            return 0;
        }
        return num%10+rec(num/10);
    }
}