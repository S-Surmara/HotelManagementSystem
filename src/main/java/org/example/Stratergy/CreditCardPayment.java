package org.example.Stratergy;

public class CreditCardPayment implements PaymentStratergy {
    @Override
    public void pay(double amount){
        // code to pay from thirdparty payment service ( like stripe )
    }

    @Override
    public void refund(double amount){
        // refund code
    }
}
