import java.util.*;
import java.lang.*;
public class P1{

    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        String name = "Mohamed";
        int age = 20;
        Date today;
        long phoneNumber =789;
        double height = 1.70;
        boolean isTall = false;
        String makedecision;
        System.out.println(name + " is " + age + " and is " + height);

        if(!isTall)
        {
            makedecision = "She is not miss";
        }else
        {
            makedecision = "She is miss";
        }
        // tell user to inptu 
        System.out.println("Enter a name");
        System.out.print("________________\n");
        String nameo;
        name = input.nextLine();
        // use nextline for

        System.out.println("Enter a name");
        System.out.print("________________\n");
        int ageo;
        age= input.nextInt();
    }
}