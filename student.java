public class Student {
private String name;
private int marks;

//constructor:initialize
public Student(String name,int marks){
    this.name = name;
    this.marks = marks;
}

//getter for name
public String getName(){
    return name;
}

//getter for marks
public int getMarks(){
    return marks;
}

//setter for marks
public void setMarks(int newMarks){
    this.marks=newMarks;
}

}

