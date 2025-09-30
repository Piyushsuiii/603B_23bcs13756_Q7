import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        try
        {
            String input = sc.nextLine();
            double n = Double.parseDouble(input);
            if (n < 0)
            {
                System.out.println("It will not calculate square root of a negative number.");
            } 
            else
            {
                double p1 = Math.sqrt(n);
                System.out.println("Square root of " + n + " is " + p1);
            }
        } 
        catch (NumberFormatException e)
        {
            System.out.println("Input is not Valid. Please enter a numeric value.");
        }
        sc.close();
    }
}
