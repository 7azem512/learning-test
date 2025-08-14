package hazem;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NoNamebank {
    private double Balance;
    public void Deposet(double amount) throws InvalidAmountException {
        if (amount <=0){
            throw new InvalidAmountException(amount+"is not valid");
        }
        Balance=Balance+amount;
    }

public double withdraw(double amount ) throws InsufficientFundsException {
        if (Balance<amount){
            throw new InsufficientFundsException("Insufficient funds");
        }
        Balance=Balance-amount;
        return amount;

}
public void balanceEnquiry(){
    System.out.println("current balance ="+Balance);
}


    public static void main(String[] args) {
        try {
            Scanner in=new Scanner(System.in);
            NoNamebank acc1=new NoNamebank();
            String option="";
            do {
                System.out.println("1.deposite");
                System.out.println("2.withdraw");
                System.out.println("3.balanceEnquiry");
                System.out.println("inter option");
                option=in.next();
                switch (option){
                    case "1":{
                        System.out.println("inter deposit amount");
                        double amt=in.nextDouble();
                        acc1.Deposet(amt);
                        acc1.balanceEnquiry();
                        break;
                    }
                    case "2":{
                        System.out.println("inter withdraw amount");
                        double amt=in.nextDouble();
                        double wd=acc1.withdraw(amt);
                        System.out.println("withdraw amount is "+wd);
                        acc1.balanceEnquiry();
                        break;
                    }
                    case "3":{
                        acc1.balanceEnquiry();
                        break;
                    }
                    default:{
                        System.out.println("invaled option");
                    }


                }
                System.out.println("do you want to contnue (yes/no) ");
                option=in.next();

            } while (option.equalsIgnoreCase("yes"));
        }catch (InvalidAmountException iae){
            System.out.println(iae.getMessage());
        }catch (InsufficientFundsException ife){
            System.out.println(ife.getMessage());
        }catch (NumberFormatException nfe){
            System.out.println(nfe.getMessage());
        }catch (InputMismatchException ime){
            System.out.println(ime.getMessage());
        }
        
        }
    }
