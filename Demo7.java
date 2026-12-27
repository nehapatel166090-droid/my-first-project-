public class Demo7{
    public static void main(String[] args){
        greek("aditya" , 20);
        greek(30 , "rohit");
    }
    static void greek(int age , String name){
        System.out.println("Hi" + name + "Your age is" + age);
    }
    static void greek(String name , int age){
        System.out.println("Hi"+" "+ name +" "+ "Your age is" +" "+ age);
    }

}

        
