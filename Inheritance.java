class Inheritance{
    public static void main(String[] args){
      Dog d=new Dog(4);
    }
}

class Animal{
    public Animal(){
        System.out.println("in Animal");
    }
     public Animal(int m){
        System.out.println("in Animal m");
    }
}
class Dog extends Animal{
    public Dog(){
        System.out.println("in Dog");
    }
     public Dog(int n){
        super(n);
        System.out.println("in Dog n");
    }
}