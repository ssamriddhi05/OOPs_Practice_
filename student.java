// // package student;
// public class student{
//     // public static void main(String[] args){
//     //     System.out.println("Hello World!");
//     // }
//     int RollNumber;
//     String Name;
//     String Department;
//     char section;

// public void studying(int No_of_hours){
//     System.out.println("the student is studying for"+No_of_hours);
// }
// public void playing(){
//     System.out.println("Student is Playing");
// }
// public void displayInfo(){
//     System.out.println("the name of the student is"+Name);
// }

// public static void main(String args[]){
//     Student student1 = new Student();
//     Student student2 = new Student();
//     student1.Department = "AI";
//     student1.Name = "Rohan";
//     student1.RollNumber = 1;
//     student1.section = 'C';
//     student1.displayInfo();
//     student2.displayInfo();
//     student1.playing();
//     student1.studying(5);
// }
// }


 // public int RollNo;
    // private String Name;
    // protected String Department;
    // char Section;
    // static String collegeName="KIET"; //class variable
package student;

public class Student {
    int RollNo;            // default
    String Name;           // default
    String Department;     // default
    char Section;          // default
    static String collegeName = "KIET"; // default

    public Student(int RollNo, String Name, String Department, char Section) {
        this.RollNo = RollNo;
        this.Name = Name;
        this.Department = Department;
        this.Section = Section;
    }

    public Student() {
        this.RollNo = 1;
        this.Name = "Saloni";
        this.Department = "CSEAI";
        this.Section = 'C';
    }

    public Student(Student obj) {
        this.RollNo = obj.RollNo;
        this.Name = obj.Name;
        this.Department = obj.Department;
        this.Section = obj.Section;
    }

    public void studying(int no_of_hours) {
        System.out.println("The student is studying for " + no_of_hours + " hours");
    }

    public void displayInfo() {
        System.out.println("The name of the student is " + Name +
                           ", Roll No: " + RollNo +
                           ", Department: " + Department +
                           ", Section: " + Section +
                           ", College: " + collegeName);
    }

    public void playing() {
        System.out.println("Student is playing");
    }

    public void payFee() {
        System.out.println("The student " + Name + " has paid the tuition fee");
    }
}

