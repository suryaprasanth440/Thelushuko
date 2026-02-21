class Armstrong{
    public static void main(String[] args) {

        for(int i=1;i<10000;i++){
            if(armstrongCheck(i)){
                System.out.print(i+" ");
            }
        }
        
    }
    public static boolean armstrongCheck(int n){
        int sum=0; 
        int temp=n;
        while(n>0){
            int digit=n%10;
            sum=(int) (sum+Math.pow(digit, 3));
            n=n/10;

        }
        if(temp==sum){
            return true;
        }
        return false;
    }
}