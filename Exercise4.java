//CREATE A PARENT CLASS WITH PARAMETERIZED CONSTRUCTOR AND DISPLAY() METHOD. EXTEND IT USING SUPER(...) AND SUPER.DISPLAY() ROM CHILD CLASS

public class Exercise4 {
    public static void main(String[] args) {
       child obj = new child(10, 20, 30, 40);
       obj.display();
    }
    
}

class parent{
    parent(int x, int y){
        System.out.println("Inside parent parameterized constructor");
    }

    void display(){
        System.out.println("Inside parent display");
    }
}

class child extends parent{
    child(int x, int y, int a, int b){
        super(a, b);
        System.out.println("Inside child parameterized constructor " +a +b);
    }

    void display(){
        super.display();
        System.out.println("Inside child display");
    }
}