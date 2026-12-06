public class Student
{
    private String firstName;
    private String lastName;
    private int gradeLevel;
    private double gpa;

    public Student(String fName, String lName, int grade)
    {
        firstName = fName;
        lastName = lName;
        gradeLevel = grade;
    }

    /**
     * Simulates a student moving up a grade. 
     * If the student's grade is greater than 12, they graduated
     * Otherwise, add one to gradeLevel
     */
    public String moveUpGrade()
    {
        if (gradeLevel < 12)
        {
            
            gradeLevel++;
            return "You are now in grade " + gradeLevel + "!";
        }
        else
        {  
            gradeLevel = 13;
            return "You graduated, congratulations!";
        }
    }
    
    /** 
     * Returns a string stating the students
     * level in school based on their grade level
     */
    public String getSchoolLevel()
    {
        if (gradeLevel < 6)
        {
            return "Elementary School";
        }
        else if (gradeLevel < 9)
        {
            return "Junior High";
        }
        else
        {
            return "High School";
        }
    }
    
    /**
     * Returns a boolean that states if the student has 
     * made the honor roll with a GPA 
     * that is greater than or equal to 3.5
     */
    public boolean isHonorRoll()
    {
        return gpa >= 3.5;
    }
    
    // Mutator method for gpa
    public void setGPA(double theGPA)
    {
        gpa = theGPA;
    }

    // Mutator method for first name
    public void setFirstName(String newFirstName)
    {
        firstName = newFirstName;
    }

    // Mutator method for last name
    public void setLastName(String newLastName)
    {
        lastName = newLastName;
    }

    // Accessor method for first name
    public String getFirstName()
    {
        return firstName;
    }

    // Accessor method for last name
    public String getLastName()
    {
        return lastName;
    }

    // Accessor method for gradeLevel
    public int getGradeLevel()
    {
        return gradeLevel;
    }
    
    // Accessor method for gpa
    public double getGPA()
    {
        return gpa;
    }

    // Custom toString method
    public String toString()
    {
        return firstName + " " + lastName + " is in grade: " + gradeLevel;
    }
}