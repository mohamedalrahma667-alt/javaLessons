   class BnankAccount {
    // attrbute 

    String name;
    int Balance = 1000;
    int age ;

    // constrctor
    public Account(){

        // default consctructro
    }
    public Account(String name){
        this.name = name;
    }

    
    public Withdraw(int amount){
        if(Balance < amount )
        {
            System.out.printl("Y");

        }

    }
    //  method- behavior

    void AskQuestion()
    {
        System.out.println("Student ");
    }

}
