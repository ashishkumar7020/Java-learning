package Challenges;

public class Challenge52 {
    // static instances variable;
      static  int maxCapacity=100;

      // non static instance variable ;
       String courseName;
       int enrollment;
     String[] enrolledStudents ;


    Challenge52(String courseName){
            this.courseName=courseName;
            this.enrollment=0;
            this.enrolledStudents = new String[maxCapacity];
        }


       static void setMaxCapacity(int maxCapacity){
           Challenge52.maxCapacity=maxCapacity;
       }

    void setEnrolledStudents(String studentName){
           enrolledStudents[enrollment] = studentName;
           enrollment++;
    }
     void unenrolledStudent(String studentName){
         System.out.println("Student Removed");
         enrollment--;
     }

    static void main() {

    }



}
