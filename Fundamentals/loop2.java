package Fundamentals;
public class loop2 
{
    public static void main (String args[])
    {
        int n = 7;
        for(int i=1 ; i<n ; i++)
        {
            System.out.println("day" + i);
            for( int j=1; j<n ; j++)
            {
                System.out.println("  " + (j+8) + " -- " + (j+9)); //concatenation happens here if we put (j+8) it resolveed
            }

        }
    }    
}
