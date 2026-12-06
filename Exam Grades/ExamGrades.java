/**
 * The ExamGrades class represents a list of student grades and provides methods
 * to determine if at least one student passed and if all students passed the course.
 */
public class ExamGrades 
{
    private int[] grades;
    private int passing;

    // Constructor with an integer array of student grades and
    // the minimum % needed to pass the exam
    public ExamGrades(int[] studentGrades, int passingPercent) 
    {
        // Creates a copy of the array parameter so that the object
        // holds a copy of the array in its attribute, not the 
        // original one used as the argument
        grades = new int[studentGrades.length];
        for (int i = 0; i < studentGrades.length; i++)
        {
            grades[i] = studentGrades[i];
        }

        passing = passingPercent;
    }

    // Determines if at least one student passed the course.
    public boolean hasAtLeastOnePass() 
    {
        // Complete this method
        
        for(int grade : grades)
        {
            if(grade >= passing)
            {
                return true;
            }
        }
        return false;
    }


    // Determines if all students passed the course.
    public boolean areAllPassing() 
    {
        // Complete this method
        for(int grade : grades)
        {
            if(grade < passing)
            {
                return false;
            }
        }
        return true;
    }
}