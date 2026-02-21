class CountEvenAndOdd{
    public static void main(String[] args){
        int[] arr=new int[100];
        int even=0;
        int odd=0;
        for(int i=0;i<arr.length;i++){
            arr[i]=(int)(Math.random()*100);
        }
        for(int n:arr){
            System.out.print(n+" ");
            if(n%2==0){
                even++;
            }
            else if(n%2==1){
                odd++;
            }
        }
        System.out.println("even numbers:"+even);
        System.out.println("odd numbers:"+odd);
        
        

    }
}