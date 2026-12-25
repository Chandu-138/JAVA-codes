package Fundamentals;
public class Switch_new
{
    public static void main()
    {
        
        String day = "friday";

        switch(day)
        {
           // case "saturday" , "sunday" :
             //   System.out.println("6 am");
              //  break;

            //case "monday" :
              //  System.out.println("8 am");
               // break;

            //default :
            //System.out.println("9 am ");
            case "saturday" , "sunday" ->  System.out.println("6 am");

            case "monday"  ->  System.out.println("7 am");


            case "tuesday"  ->  System.out.println("8 am");

            default -> System.out.println("10 am");

            
        }

    }
    
}
