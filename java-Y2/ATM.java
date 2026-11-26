 import java.util.Scanner;
public class ATM {
    public static void main(String[] arg) {



        
        Scanner input = new Scanner(System.in);
       String[] menu = {"1/ Balance info","2/Withdraw","3/Deposite","4/TransactionH","5/Exit"};
        int attemp = 0;
        int UserPasword;
        final int PIN= 1234;
        double Balance = 5000;
        int []transactionhistory = {0,0,0};
        double Withdraw;
        double Deposit;
    
        
       

     do
        {  
            
            System.out.println("Please Enetr a Pasword : ");
            UserPasword = input.nextInt();
            attemp++;

        }while(UserPasword != PIN && attemp < 3);
        if(UserPasword != PIN)
        {

            System.out.println("You are Tried 3 and falied");
            System.out.println("Thank you For using ATM ");
        }else
        {

             
           
            int Choice = 0;
          // Entering Successfully to ATM
            while(Choice != 5)
            {

                for(int i = 0;i < menu.length;i++)
                {
                       
                     System.out.println(menu[i]);

                }
                

                do{

                
                  System.out.println("\nPLease Enter Your Choice from 1-5");
                  Choice = input.nextInt();
                }while(Choice > 5 || Choice < 1);
                 if(Choice ==1)
                 {

                    System.out.println("=====================");
                    System.out.println("Your Balance " + Balance);
                    System.out.println("=====================");
                 }else if(Choice ==2)
                 {

                    System.out.println("\nEner Amonut to Withdraw ? ");
                    Withdraw = input.nextDouble();
                    while(Withdraw <= 0 || Withdraw > Balance)
                    {
                        System.out.println("Sorry,Insfutiont Balance or invalid amount,Try Agin");
                          Withdraw = input.nextDouble();
                    }
                    Balance =  Balance -   Withdraw ;
                    transactionhistory[1] += Withdraw ;
                    System.out.println("[Deposit successfull ]");
                    System.out.println("=====================");

                 }else if(Choice == 3)
                 {
                    do { 
                        
                    
                    System.out.println("\nEnte amount to Deposite ? ");
                    Deposit = input.nextDouble();
                    } while (Deposit <=0);
                    Balance += Deposit;
                    System.out.println("\n [Deposite Succesful !]");
                    System.out.println("\n Your Current Balance after Deposite : ");
                    System.out.println("\n Balance : " + Balance);
                     transactionhistory[2] += Deposit;
                     System.out.println("=====================");

                 }else if(Choice ==4)
                 {
                    transactionhistory[0] += Balance;
                    System.out.println("\n== === Today Transction History === ==\n");
                    for(int i = 0;i<= 2;i++)
                    {
                        
                        System.out.println( menu[i] + " : " + transactionhistory[i]);
                        
                    }
                    System.out.println("==============================");


  
                 }
               
            }

        }
      
       
 input.close();

    }
}


