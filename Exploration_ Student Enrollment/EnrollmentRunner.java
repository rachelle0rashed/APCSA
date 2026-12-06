public class EnrollmentRunner 
{
    public static void main(String[] args) 
    {
        // Create an instance of EnrollmentSystem.
        EnrollmentSystem karelHigh = new EnrollmentSystem();
        
        // Create a Student objects
        Student student1 = new Student("Alice");
        Student student2 = new Student("Karl");
        
        // Enrolling student in karelHigh enrollment system
        student1.enroll(karelHigh);
        student2.enroll(karelHigh);
        
        // Print out the enrollment status.
        System.out.println("\n" + karelHigh);
        student1.printThis();
    }
}