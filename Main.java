public class Main{

    public static double total_marks(Student[] students){
        double total = 0;
        for(Student s : students){
            total += s.marks;
        }
        return total;
    }

    public static double average(Student[] students){
        return total_marks(students) / students.length;
    }

    public static void main(String[] args){
        Student[] students = {                        
           new Student("John", "8th", 58.5),
           new Student("Alex Jones", "9th", 67.0),
           new Student("Sam", "8th", 72.5),
           new Student("Dean", "10th", 80.0),
           new Student("Dani", "9th", 90.5),
           new Student("E", "8th", 60.0)

        };

        int stulength = students.length;
 
        for(int i = 0; i<stulength; i++){
            System.out.println("Student name = " + students[i].name + ", Student grade = " + students[i].grade + ", Student marks = " + students[i].marks);
        }

        System.out.println("total marks = " + total_marks(students));
        System.out.println("Average marks = " + average(students));

    }
}