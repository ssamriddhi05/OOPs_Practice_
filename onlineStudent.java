package student;

puclic class OnlineStudent extends student{
    String platform;
    int InternetSpeed;
    
    public OnlineStudent(int RollNo,String Name,String Department,char Section,int InternetSpeed,String platform){
        super(RollNo,Name,Department,Section);
        this.platform = platform;
        this.InternetSpeed = InternetSpeed;
    }

    public void submitAssignmentOnline(){
        System.out.println("The student has submitted the assignment in soft copy");
    }
    public void payFee(){
        System.out.println("The student in classroom"+class_room+"has submitted the tution fee + platform fee");
    }

}