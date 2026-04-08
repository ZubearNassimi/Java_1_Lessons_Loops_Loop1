package Lessons.Loops;
/*
	Demonstrates while loop
*/
public class Loop1
{
    public static void main (String args[ ])
    {
        int value = 5;

        while (value > 0)
        {
            System.out.println("Current value = " + value--);
        }
        System.out.println(value);
    }
}
