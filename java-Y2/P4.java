
import java.util.Scanner;
public class P4 {
    

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        String MovieTitle = "MBC2";
        String Choice;

        if(MovieTitle.equals("MBC2"))
        {
            System.out.println("Good");

        }else
        {
            System.out.println("Bad");
        }
        System.out.println("\nEnter Accecpt Termv: ");
        Choice = input.nextLine();
     
        // Chocie.equalsIgnoreCase ("y") = Choice.equals("Y") || Choice.equals("y")حرف ككبير وصغير
        if(Choice.equalsIgnoreCase ("y"))
        {

             System.out.println("Hi");
        }
        else{
              System.out.println("H");
        }

        // toupper case

        String Ch = "yes";
        System.out.println(Ch.toUpperCase());

        // search by index

        String poem = "Nothing-happen";
        System.out.println(poem.indexOf('h'));
        System.out.println(poem.indexOf(""));

    //  search by chr
        System.out.println(poem.charAt(0));

        String poems[] = poem.split("-");
        System.out.println(poems[0]);
        
        // Remove space
        String K = "   Google  ";
        System.out.println(K.trim());

        // contain

        System.out.println(K.contains("g"));

       int age = 18;

       String adult = (age >= 18) ? "He is adult" : "He is no adult";

       System.out.println(adult);

       








    }
}
