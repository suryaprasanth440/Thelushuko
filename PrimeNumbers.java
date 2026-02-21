class PrimeNumbers{
    public static void main(String[] args) {
        

        for(int j=100;j<200;j++){
            if(primeCheck(j)){
                System.out.print(j+" ");
            }
        }
    }
    public static boolean primeCheck(int n){
        int count=0;
        for(int i=1;i<=n/2;i++){ 
               if(n%i==0){
                count++;
               }
        }
        if(count==1){
            return true;
        }
        return false;
    }
}