public class Array5
{
    public static void main(String args[])
    {

        //primitive array

        int arr[] = { 10,20,30,40,50};
        System.out.println(" primitive array: ");
         System.out.print(" ");

        for(int num : arr)
        {
            System.out.print(num + " ");
        }

        System.out.println(" ");
        System.out.println(" ");
        // Refernce Array

        String names[]={ "chandu", "ram", "nani"};

         System.out.println(" Refernce array: ");

        for(String name : names)
        {
             System.out.print(name + " ");
        }

         System.out.println("  ");



    }
}