class SecondLargest{
    public static void main(String[] args) {
        int[] arr={23,34,45,56,78,13,17,98,98,79,79};
        int largest=arr[0], second=arr[0];
         for(int i=0;i<arr.length;i++){
            if(largest<arr[i]){
                second=largest;
                largest=arr[i];
            }
            else if(largest!=arr[i] && arr[i]>second){
                second=arr[i];
            }

        }
        System.out.println("largest: "+largest+ "\nsecond largest:"+second);

    }
}