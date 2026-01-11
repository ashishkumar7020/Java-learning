package Challenges;


import java.util.Comparator;
import java.util.PriorityQueue;

public class Challenge94 {



    static void main() {

      PriorityQueue<Student>  queue = new PriorityQueue<>(new Comparator<Student>() {
          @Override
          public int compare(Student student1, Student student2) {
              return student1.getGrade() - student2.getGrade();

          }
      });

      queue.offer(new Student('b', "Ashish"));
      queue.offer(new Student('a', "Maddy"));
      queue.offer(new Student('c', "Kunal"));
      queue.offer(new Student('d', "Ankul"));
      queue.offer(new Student('a', "Himanshu"));
      queue.offer(new Student('e', "Rahul"));


      System.out.printf("Queue is %s",queue );
      System.out.println(queue);


  }



    private static class Student{
        private String name ;
        private char grade ;

        public Student(char grade, String name) {
            this.grade = grade;
            this.name = name;
        }

        public char getGrade() {
            return grade;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return name +" "+grade;
        }
    }

}
