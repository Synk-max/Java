
/**
 * The StudentTester class tests the Student class by creating three Student objects
 *with name grades and their grade average
 *
 * Milind Tuladhar
 * Dec 2nd
 */
public class StudentTester
{
    public static void main(String args []){
        
    // first student object with default constructor
    Student student1 = new Student();
    
    //using setter methods to assign the student's name and grades
    student1.setName("Indigo");
    student1.setGrade1(85);
    student1.setGrade2(90);
    
    //two objects with parameterized constuctors
    Student student2= new Student("Arin",90,90);
    Student student3 = new Student("Sasha",92,84);
    
    //using getter methods to access private instance variables
    String name1 = student1.getName();
    int grade1a = student1.getGrade1();
    int grade2a = student1.getGrade2();
    double average1 = student1.Average();
    
    String name2 = student2.getName();
    int grade1b = student2.getGrade1();
    int grade2b = student2.getGrade2();
     double average2 = student1.Average(grade1b,grade2b);
     
    String name3 = student3.getName();
    int grade1c = student3.getGrade1();
    int grade2c = student3.getGrade2();
    double average3 =student3.Average();
    
    
    //displaying all the output
    System.out.println("Student\tGrade1\tGrade2\tAverage");
    System.out.println("================================");

    System.out.println(name1 + "\t" + grade1a + "\t"+grade2a + "\t" + average1);

    System.out.println(name2 + "\t" + grade1b + "\t"+ grade2b + "\t" + average2);

    System.out.println(name3 + "\t" + grade1c + "\t" + grade2c + "\t" + average3);
}
}