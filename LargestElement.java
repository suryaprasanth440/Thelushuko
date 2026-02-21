class LargestElement{
    public static void main(String[] args) {
        int[] arr={45,89,7,12,9,98};
        int large=arr[0];
        for(int i=0;i<arr.length;i++){
            if(large<arr[i]){
                large=arr[i];
            }
        }
        System.out.println("largest number is "+large);
    }
}