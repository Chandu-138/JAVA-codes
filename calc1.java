 class Calculator
{
        public int add(int n1 , int n2)

        {
                int r = n1 + n2;
                return r;
        }
}
          public class calc1
      {     
                public static void main(String[] args)
          {
                int num1 = 3;
                int num2 = 4;

                Calculator calc = new Calculator(); //calc is obj name
                
                int result = calc.add(num1,num2);
                System.out.println(result);

          }
      }
// object oriented programming
// objects and class
// class is nothing but blue print for creating objects
// objects are manufactured by jvm
//every obj have properties and methods
// object is instance of class
// object is created by using new[keywoed] " "();
