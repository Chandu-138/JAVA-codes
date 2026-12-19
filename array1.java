public class array1 
{
    public static void main (String args[])
    {
        //int num[] = {3,4,5,6};
        //num[1] = 6;
       int num [] = new int [4]; //  Declaration of array 
       
       num[0]=4;
       num[1]=5;
       num[2]=7;
       num[3]=9;

            System.out.println("The array elements are:");
       
            for(int i=0 ; i<4 ; i++)
        {
            System.out.print(  num[i] );
            System.out.print( " ");
        }

    }    
}
