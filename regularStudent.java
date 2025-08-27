package student;
public class regularStudent extends Student{
    int attend_per;
    String class_room;
    
    public regularStudent(int RollNo,String Name,String Department,char Section,int attend_per,string class_room){
        super(RollNo,Name,Department,section);
        this.attend_per=attend_per;
        this.class_room=class_room;
    }
    // public regularStudent(){

    // }
    public void submitAssignment(){
        System.out.println("The student has submitted the assignment in hard copy");
    }
    public void payFee(){
        System.out.println("The student in classroom"+class_room+"has submitted the tution fee + platform fee");
    }
    // public void displayInfo(){

    // }

}
// package student;

// public class regularStudent extends Student {
//     int attend_per;
//     String class_room;

//     public regularStudent(int RollNo, String Name, String Department, char Section, int attend_per, String class_room) {
//         super(RollNo, Name, Department, Section);
//         this.attend_per = attend_per;
//         this.class_room = class_room;
//     }

//     public void submitAssignment() {
//         System.out.println("The student has submitted the assignment in hard copy");
//     }

//     @Override
//     public void payFee() {
//         super.payFee(); // call parent method first
//         System.out.println("The student in classroom " + class_room + " has submitted the tuition fee + platform fee");
//     }

//     @Override
//     public void displayInfo() {
//         super.displayInfo();
//         System.out.println("Attendance: " + attend_per + "%, Classroom: " + class_room);
//     }
// }
