import java.util.ArrayList;

public class Roster
{
    // Copy and paste the instance variable, constructor,
    // and addStudent method from the previous activity here:
    
    private ArrayList<Student> classList;
    
    public Roster()
    {
        // Initialize Arraylist variable (and allocate memory)
        // with a new student arraylist
        
        classList = new ArrayList<Student>();
        
    }
    
    

    // Overloaded method: adds a new student at a specific spot in the list
    public void addStudent(String name, int grade)
    {
        // Write your code here
        Student newStudent = new Student(name, grade);
        classList.add(newStudent);
        
        
    }
    

    // Returns the name of the student at a given index
    public void addStudent(int index, String name, int grade)
    {
        // Write your code here
        if(index >= 0 && index < classList.size())
        {
            Student newStudent = new Student(name, grade);
            classList.add(index, newStudent);
        }
        else
        {
            System.out.print("Invaild index");
            
        }

        
        
    } 
    
    public String getStudentName(int index)
    {
        // Write your code here
        
        if(index >= 0 && index < classList.size())
        {
            return classList.get(index).getName();
        }
        else
        {
            return "Invalid index";
        }
        
        
    }

    // Returns the name of the last student in the list
    public String getLastStudentName()
    {
        // Write your code here
        
        if(!classList.isEmpty())
        {
            return classList.get(classList.size() - 1).getName();
        }
        else
        {
            return "No students in roster";
        }
        
        
    }

    // Returns how many students are in the list
    public int getClassSize()
    {
        // Write your code here
        
        return classList.size();
    }

    // Returns a string with all student names in the list
    public String getClassList()
    {
        String names = "";
        for (Student s : classList)
        {
            names += s.getName() + "\n";
        }
        return "Student Class List:\n" + names;
    }
}