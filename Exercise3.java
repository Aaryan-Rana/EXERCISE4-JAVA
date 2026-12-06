//CREATE PERSON,EMPLOYEE,MANAGER CLASSES. STORE COMMON AND SPECIALIZED INFORMATION AND DISPLAY ALL DETAILS

public class Exercise3 {
   public static void main(String[] args) {
    employee obj1 = new employee();
    obj1.displayDetails();

    manager obj2 = new manager();
    obj2.displayDetails();
   } 
}

class person{
    String name;
    int age;
    private int password;

    void displayDetails(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class employee extends person{
   String name = "Aaryan";
   int age = 19;
    double salary = 50000.0;
   private int password = 1234;

   void displayDetails(){
        super.displayDetails();
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Password: " + password);
    }
}

class manager extends employee{
   String name = "Alok";
   int age = 20; 
   String department = "IT";
 private int password = 5678;

 void displayDetails(){
        super.displayDetails();
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Password: " + password);
    }
}

