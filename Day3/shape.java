package Day3;

public class shape {
    void describe(){
        System.out.println("I an a shape");
    }
}

class circle extends shape {
    void drawcircle(){
        System.out.println("Drawing circle");
    }
}

class rectangle extends shape {
    void drawrectangle(){
        System.out.println("Drawing rectangle");
    }
}
