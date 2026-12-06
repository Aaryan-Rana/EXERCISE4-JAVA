//CREATE PERSON CLASS WITH NAME AND AGE. EXTEND IT WITH STUDENT AND ADD ROLLNUMBER AND BRANCH. USE A CONSTRUCTOR AND DISPLAY METHODS

public class Exercise1 {
    public static void main(String[] args) {
        student obj = new student();
        obj.displayname();
        obj.displayage();
        obj.displayrollno();
        obj.displaybranch();
    }
}

class person{
    String name = "Aaryan";
    int age = 19;
    
    void displayname(){
        System.out.println("Name is: " +name);
    }
        void displayage(){
        System.out.println("Age is: " +age);
    }
}

class student extends person{
    int rollno = 46;
    String branch = "Computer";

    // // void displayname(){
    // //     System.out.println("Name is: " +name);
    // // }

    // // void displayage(){
    // //     System.out.println("Age is: " +age);
    // }

    void displayrollno(){
        System.out.println("Rollno. is: " +rollno);
    }

    void displaybranch(){
        System.out.println("Branch is: " +branch);
    }
}