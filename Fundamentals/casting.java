package Fundamentals;
class casting  // casting is explicit coversion    ; coversion is just conversion using assignment operators  
{
    public static void main (String args[])
    {
            // byte a = 120;
            int b = 12;
            byte k = (byte) b; //type casting 
            System.out.println(k); 
           
            float f = 5.6f;
            int t = (int) f;   // casting
            System.out.println(t);            
            
            // type promotion
            byte c = 20;
            byte e = 30;
            int result = c*e;
            System.out.println(result);




    }
} 

// if int range is bigget than byte range then when we type cast to byte then byte will do modulus with given numbr mod range of byte
