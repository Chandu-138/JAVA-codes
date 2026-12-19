class Student

{
        int roll;
        String name;
        int marks;
}

       public  class student_arr
{

   public static void main(String args[])
   
   {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        

        s1.roll=5;
        s1.name="mohan";
        s1.marks=100;

        
        s2.roll=6;
        s2.name="chandu";
        s2.marks=101;

        
        s3.roll=7;
        s3.name="srav";
        s3.marks=104;



        Student students[]= new Student[3]; // array of students of size 3 created
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;

        for(int i=0 ; i<students.length ; i++)
        {
                System.out.println(students[i].name + ":" + students[i].marks);
        }



   }
}
