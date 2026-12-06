public class Student
{
    private String name;
    private boolean enrolled;

    public Student(String name)
    {
        this.name = name;
        this.enrolled = false;
    }

    // Change enrollment status and process enrollment of student
    public void enroll(EnrollmentSystem es) 
    {
        this.enrolled = true;
        es.processEnrollment(this);
    }
    
    public void printThis() 
    {
        System.out.println(this);
    }

    public String getName()
    {
        return this.name;
    }

    public String toString()
    {
        return "Student: " + this.name + " | Enrolled: " + this.enrolled;
    }
}