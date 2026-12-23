import java.util.*;
public class Accessmodifier {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        Bankaccount acc = new Bankaccount("PrinceS" , "ThanksUniverse279");
        acc.getbalance("ThanksUniverse279");
        acc.setpassword("gALAT" , "ThanksGod");
        acc.setpassword("ThanksUniverse279" , "ThanksGod");
        System.out.println(acc.login("PrinceS" ,"ThanksGod"));
        acc.deposit(1000000);
        acc.getbalance("ThanksGod");
    } 
}

class Bankaccount{
    private String Username;
    private String Password;
    private double Balance;
    public double Deposit;

    Bankaccount(String Username , String Password){
        this.Username = Username;
        this.Password = Password;
    }
    
    void setpassword(String OldPassword , String NewPassword){
        if(this.Password.equals(OldPassword) && NewPassword.length()>=8){
            this.Password = NewPassword;
            System.out.println("Password Changed Successfully");
        }else{
            System.out.println("Password Change Failed");
        }

    }public boolean login(String Username , String Password){
        if(this.Username.equals(Username) && this.Password.equals(Password)){
            System.out.println("Login Successful");
            return true;
        }else{
            System.out.println("Login Failed");
            return false;
        }
    }

    void getbalance(String Password){
        if(this.Password.equals(Password)){
            System.out.println("The balance is: " + this.Balance);
        }else{
            System.out.println("Incorrect Password");
        }
    }

    void deposit(double amount){
        if(amount>0){
            this.Balance += amount;
            System.out.println("Deposit Successful");
        }else{
            System.out.println("Invalid Amount to be Deposited");
        }
    }
}
