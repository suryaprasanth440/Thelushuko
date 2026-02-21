
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class MoveZeroesToEnd{
    public static void main(String[] args){
        int[] nums={12,43,56,0,0,87,0,34,0};
        List<Integer> l1=new ArrayList<>();
        List<Integer> l2=new ArrayList<>();
        for(int n:nums){
            if(n==0){
                l1.add(n);
            }
            else{
                l2.add(n);
            }
        }
        l2.addAll(l1);
        System.out.println(l2);

        int size=nums.length;
        if(size==0 ||size==1){
            return;
        }
        int nz=0,z=0;
        
        while(nz<size){
            if(nums[nz]!=0){
                int temp=nums[nz];
                nums[nz]=nums[z];
                nums[z]=temp;
                nz++;
                z++;
            }
            else{
                nz++;
            }
        }
       
        
        System.out.println(Arrays.toString(nums));
        
    }
}