class MethodOverload{
   public static void main(String[] args){
    calculator cal=new calculator();
    
     int res=  cal.add(10,10);
     double res2=cal.add(23,34.9);
     System.out.println(res2);
       
   }
}

class calculator{
    int add(int num1,int num2){
        return num1+num2;
    }
     double add(int num1,double num2){
        return num1+num2;
    }
}