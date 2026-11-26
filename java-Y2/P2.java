import java.util.Scanner;
public class P2 {


    public static void main(String args[])
    {
      
        String studentName;
        Scanner input = new Scanner(System.in);
          

        System.out.println("=============First============");
         for(int i = 1;i<=5;i++)
         {
            for(int j = 1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.print("\n");
         }


  
         int[] StudentGrade = {50,70,90};
         for(int i = 0;i < StudentGrade.length;i++)
         {
           
                System.out.println(StudentGrade[i]);

         }

         int i = 0;
         while(i <=10)
         {
            System.out.print( "[" + i + "]");
            i++;
         }

         final int PASWORD = 1234;
         int UserPaswworrd;

        
         do
         {
         System.out.println("\nPlease Enter s Pasword : ");
         UserPaswworrd = input.nextInt();
         }while(UserPaswworrd != PASWORD);

    

    }
}
