class StringPalindrome{
    public static void main(String[] args){
        String str="malayalam";
       if(palindromeCheck(str)){
        System.out.println("palindrome");
       }
       else{
        System.out.println("not a palindrome");
       }

        
    }

    static boolean palindromeCheck(String str){
        int left=0;
        int right=str.length()-1;
        char[] ch=str.toCharArray();
        while(left<right){
            if(ch[left]!=ch[right]){
               return false;
            }
            left++;
            right--;
        }
        return true;
    }
}