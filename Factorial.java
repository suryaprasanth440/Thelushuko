class Factorial{
    public static void main(String[] args) {
        for(int i=1;i<10;i++){
            System.out.print(fact(i)+" ");
        }
    }

    public static long fact(int n){
        if(n<=1){
            return 1;
        }
        return n*fact(n-1);
    }
}