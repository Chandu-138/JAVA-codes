public class array2 
{
    public static void main (String args[])
    {
        int num[][] = new int[4][4];
        num[0][0]=1;
        num[0][1]=2;
        num[0][2]=3;
        num[0][3]=4;
        num[1][0]=5;
        num[1][1]=6;
        num[1][2]=7;
        num[1][3]=8;
        num[2][0]=9;  

    
         
    System.out.println("The jagged array is: ");
    for( int i=0 ; i<4 ; i++)
    {
        for(int j=0 ; j<4  ; j++)
        {
            System.out.print( num[i][j] + " ");
            
        }
       System.out.println(" "); 
    }

        
    }
}
