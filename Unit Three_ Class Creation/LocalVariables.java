public class Variables
{
    static int a = 10;
    
    public static void main(String[] args)
    {
        System.out.println(addFive(12));
        
        System.out.println(addFive());

    }
    
    public static int addFive(int a){
        return a + 5;
    }
    
    public static int addFive(){
        return a + 5;
    }
}