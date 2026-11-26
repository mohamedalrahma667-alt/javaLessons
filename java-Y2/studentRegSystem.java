import java.util.Scanner;
public class studentRegSystem {
    

    public static void main(String[] arg)
    {

        
        Scanner input = new Scanner(System.in);

        sstudent S1 = new sstudent();
        int Length;
        System.out.println("Enter number of Student : ");
        Length = input.nextInt();
        sstudent arr[] = new sstudent[Length];

        for(int i = 0;i < Length;i++)
        {
             arr[i] = new sstudent();
              System.out.println("Enter a Student  name: ");
              arr[i].Name =input.nextLine();
              System.out.println("Enter RollNumber:  ");
              arr[i].RollNumber =input.nextInt();

              int RollNumber ;
    String Name;
    char Gender;
    int DateOfBirth;
    String AcadimcYear;
    String Faculty;

        }







    }
}
