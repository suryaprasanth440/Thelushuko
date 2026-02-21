class WordReverse{
    public static void main(String[] args){
        String words="Java is a programming language";
        String[] word=words.split(" ");
        String individualReverse="";

        for(String s:word){
            String rev=new StringBuilder(s).reverse().append(" ").toString();
            individualReverse=individualReverse+rev;
        }
        System.out.println(individualReverse);
    }
}