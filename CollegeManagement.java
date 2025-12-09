
public class CollegeManagement {
public static void main(String[] args) {
  
    teacher ob1 = new teacher( "RA2311003020526", "ABHINAV", "09.08.2005", "AP-881 13th main road ,Anna Nagar west ,Chennai-40",9344790864L, "CSE");
   teacherM(ob1);
}

static void teacherM(teacher ob1){
    System.out.println("ROLL NO: " + ob1.id);
    System.out.println("Name: "+ob1.name);
    System.out.println("Address: "+ob1.address);
    System.out.println("Date Of Birth: "+ob1.dob);
    System.out.println("Phone Number: "+ob1.PhoneNumber);
    System.out.println("Department: "+ob1.Department);
}
    }

class person {
    String id;
    String name;
    String dob;
    String address;
    long PhoneNumber;
    String Department;

    person (String id, String name){
        this.id = id;
        this.name = name;
    }

    person(String id){
        this.id = id;
    }
}

class student extends person {
int passoutYear;
student(String id){
super(id);


}

}

class teacher extends person
{
    String designation;
    teacher(String st1,String st2 ,String st3,String st4,long st5,String st6){
        super(st1, st2);
        this.id = st1;
        this.name = st2;
        this.dob = st3;
        this.address = st4;
        this.PhoneNumber= st5;
        this.Department = st6;
        
    }
}

class teachingTeacher extends teacher{
    String sub;
    teachingTeacher(String st1, String st2, String st3, String st4,long st5, String st6){
        super(st1, st2, st3, st4,st5,st6);
    }
}

class nonTeaching extends teacher{
    String role;
    nonTeaching(String st1, String st2, String st3, String st4,long st5,String st6){
        super(st1, st2, st3, st4,st5,st6);
    }
}