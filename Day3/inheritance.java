//inheritance is object oriented programming feature in which a claass derives from another

public class inheritance {
    public static void main(String[] args) {
        
    
    int res = 0;
    Demo2 obj = new Demo2();
    res = obj.num3;
    Demo1 obj2 = new Demo1();
    int res2 = 0;
    res2 = obj.num1;
    }

}

class Demo1{
    int num1 = 10;
    int num2 = 20;

    void display(){
        System.out.println("Inside display");
    }

    void fun(){
        System.out.println("INside fun");
    }

}

