public class jagged 
{
   public static void main(String args[])
   {
        int num[][]= new int[3][];

        num[0]=new int[3];
        num[1]=new int[4];
        num[2]=new int[5];


        for(int i=0; i<num.length; i++) // row length
        {
            for(int j=0 ; j<num[i].length; j++) // col size 
            {
                num[i][j]=(int)(Math.random() * 10); // math is lib give random values 
            }

        }
            // Enhenced  for loop we dont want to mention size anywhere 

            for ( int n[] : num)
            {
                for (int m : n)

                    {
                        System.out.print(m  + " ");

                    }

                    System.out.println();

            }

    }

}
