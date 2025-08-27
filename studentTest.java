package student;
public static void main(String[] args){
        Student student1 = new Student(1, "Addy", "CSEAI", 'C');
        Student student2 = new Student();
        Student student3 = new Student(student1);

        regularStudent rs = new regularStudent(1, "Sam", "CSEAI", 'C', 80, "H506");
        rs.displayInfo();
        rs.payFee();

        student1.displayInfo();
        student1.payFee();
        

        // Student.collegeName="IIT GUWAHATI";
        // student1.Department="AI";
        // student1.Name="Rohan";
        // student1.RollNo=1;
        // student1.Section='C';
        // student1.displayInfo();
        // student1.playing();
        // student1.studying(6);
        // student2.displayInfo();
        // student2.studying(9);
        // student3.displayInfo();
    }