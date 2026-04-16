import java.util.ArrayList;

public class StudentAnalyzer{
    private ArrayList<Student> studentsList;

    //constructor:initialize
    public StudentAnalyzer(ArrayList<Student> studentList){
        this.studentsList=studentList;
    }

    //(a)Count students above threshold
    public int countAboveThreshold(int threshold){
        int count = 0;
        
        for(int i=0;i<studentsList.size();i++){
            if(studentsList.get(i).getMarks()>threshold){
                count++;
            }
        }
        return count;
    }

//(b)Remove failing students
public void RemoveFailingStudents(int threshold){
    for(int i=studentsList.size()-1;i>=0;i--){
        if(studentsList.get(i).getMarks()<threshold){
            studentsList.remove(i);
        }
    }
}


//(c)find top students
public Student findTopStudent(){
Student top = studentsList.get(0);

for(int i=1;i<studentsList.size();i++){
    if(studentsList.get(i).getMarks()>top.getMarks()){
        top = studentsList.get(i);
    }
}
return top;
    
}

//(d)Get students above threshold
public ArrayList<Student> getTopStudents(int threshold){
    ArrayList<Student> result = new ArrayList<>();
    
    for(int i=0;i<studentsList.size();i++){
        if(studentsList.get(i).getMarks()>=threshold){
            result.add(studentsList.get(i));
        }
    }
    return result;
    }

    //(e)Check duplicate names
    public boolean hasDuplicateNames(){
        for(int i=0;i<studentsList.size();i++){
            for(int j=i+1;j<studentsList.size();j++){
                if(studentsList.get(i).getName().equals(studentsList.get(j).getName())){
                    return true;
                }
            }
        }
        return false;
    }

    //(f)check if sorted
    public boolean isSorted(){
        for(int i=0;i<studentsList.size() -1;i++){
            if(studentsList.get(i).getMarks()>studentsList.get(i+1).getMarks()){
                return false;
            }
        }
        return true;
    }

    //(g)countImproving pairs
    public int countImprovingPairs(){
        int count=0;
        
        for(int i=0;i<studentsList.size();i++){
            for(int j=i+1;j<studentsList.size();j++){
                if(studentsList.get(i).getMarks()<studentsList.get(j).getMarks()){
                    count++;
                }

            }
        }
        return count;
    }



    //MAIN METHOD entering of code and data
    public static void main(String[] args){
        ArrayList<Student> studentsList = new ArrayList<>();

        //adding 10 students
        studentsList.add(new Student("Ali",86));
        studentsList.add(new Student("Muhammad",92));
        studentsList.add(new Student("Ayesha",78));
        studentsList.add(new Student("Ali",60));
        studentsList.add(new Student("John",55));
        studentsList.add(new Student("Emma",80));
        studentsList.add(new Student("Zara",90));
        studentsList.add(new Student("Mike",70));
        studentsList.add(new Student("Sara",99));
        studentsList.add(new Student("David",45));

        StudentAnalyzer analyzer = new StudentAnalyzer(studentsList);
        
        System.out.println("count above70: " + analyzer.countAboveThreshold(70));

        analyzer.RemoveFailingStudents(50);
        System.out.println("Failing students removed");

        Student top= analyzer.findTopStudent();
        System.out.println("Top student: " + top.getName() + " " + top.getMarks());
        
        ArrayList<Student> topStudents = analyzer.getTopStudents(80);
        System.out.println("Top students (>=80):");
        for(Student s : topStudents){
            System.out.println(s.getName() + " " + s.getMarks());
        }

        System.out.println("Has duplicate names: " + analyzer.hasDuplicateNames());

        System.out.println("Is sorted: " + analyzer.isSorted());
        
        System.out.println("Improving pairs count: " + analyzer.countImprovingPairs());
