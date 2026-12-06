public class ExamGradesRunner
{
    public static void main(String[] args) 
    {
        int[] studentGrades = {55, 70, 85, 90, 45};

        // Create new ExamGrades object with student grades array
        // and passing rate of 60:
        
        ExamGrades exam = new ExamGrades(studentGrades, 60);
        
        
        

        // Print out results of at least one student passing method:
        
        System.out.println("At least one student passed: " + exam.hasAtLeastOnePass());
        
        // Print out results of all students passing method:
        System.out.println("All students passed: " + exam.areAllPassing());
    
    }
}