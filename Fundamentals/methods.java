package Fundamentals;
class computer
{
    void playMusic() //method
    {
        //behaviour
        System.out.println("play music");

    }

    public String getMePen(int cost) // string is return type
    {   
        if(cost >= 10)
        return "pen";
        else
            return "nothing";
    }
    
}

public class methods 

{
    public static void main(String args[])
    {

     computer obj1 = new computer();
     obj1.playMusic();
    computer obj2 = new computer();
    String str = obj2.getMePen(8);

     System.out.println(str);
    
    }
}

// method is used to define behaviour in class