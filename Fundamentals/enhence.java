package Fundamentals;
public class enhence //ENHENCE LOOP 
{
    public static void main(String args[])
    {
        int arr[] = new int[4];
        arr[0]=6;
        arr[1]=7;
        arr[2]=8;
        arr[3]=9;
    
        for( int n: arr ) // gives the value store in variable n from array arr
        // it gives values not index one value at a time 
        {
            System.out.println(n);
        }
        
        
    
    }
    
}
