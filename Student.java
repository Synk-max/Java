
/**
 * This program creates Student objects using two types of constructors
 * and contains methods to access the private instance variables in Student class
 *
 * Milind Tuladhar
 * Dec 2nd
 */
public class Student
{
    //Instance variables
    private String myName;
    private int myGrade1;
    private int myGrade2;
    
    //Default Constructor
    public Student(){
        myName = "";
        myGrade1 = 0;
        myGrade2 = 0;
    }
    
    //Parameterized constructors
    public Student(String name){
        myName= name;
        myGrade1 = 0;
        myGrade2 = 0;
        
    }
    
    //Overloaded Constructor
    public Student(String name, int grade1, int grade2){
        myName=name;
        myGrade1 = grade1;
        myGrade2 = grade2;
    }
    
    //Getter Methods start here
    public String getName(){
        return myName;
    }
    
    public int getGrade1(){
        return myGrade1;
    }
    
    public int getGrade2(){
        return myGrade2;
    }
    
    //setter methods start here
    public void setName(String name){
        myName = name;
    }
    public void setGrade1(int grade1)
    {
        myGrade1 = grade1;
    }
   
    public void setGrade2(int grade2)
    {
        myGrade2 = grade2;
    }
    
    //Average methods to calculate average of grades
    public double Average(){
        return (myGrade1+myGrade2)/2.0;
    }
    
    //Average parameterized method
    public double Average(int grade1, int grade2){
        return (grade1+grade2)/2.0;
    }
}

    
