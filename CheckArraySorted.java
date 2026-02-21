class CheckArraySorted{
    public static void main(String[] args){
        int[] arr={1,3,4,5,6,7,8};
        if(sortedCheck(arr)){
            System.out.println("Array is sorted");
        }
        else{
             System.out.println("Array is not sorted");
        }
       
        
    }
    public static boolean sortedCheck(int[] nums){

        for(int i=1;i<nums.length;i++){
            if(nums[i]<nums[i-1]){
                return false;
            }
        }
        return true;
    }
}