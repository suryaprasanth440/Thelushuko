
import java.util.Arrays;

class StringReverse{
    @SuppressWarnings("empty-statement")
    public static void main(String[] args){
       
        String str="surya prasanth";
        String rev=new StringBuilder(str).reverse().toString();
        System.out.println("reversed string is:"+rev);

        char[] ch=str.toCharArray();
        int left=0;
        int right=str.length()-1;
        while(left<right){
            char temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
        //System.out.println(Arrays.toString(ch));
        String reverse=new String(ch);
        System.out.println(reverse);
        String[] arr={"java","springboot","docker"};
        String res=String.join("-",arr);
        System.out.println(res);
    }
}