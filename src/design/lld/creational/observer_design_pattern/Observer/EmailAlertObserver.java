package design.lld.creational.observer_design_pattern.Observer;

import design.lld.creational.observer_design_pattern.Observable.StockObservable;

public class EmailAlertObserver implements NotificationAlertObserver{
    StockObservable observable;
    String email;
    EmailAlertObserver(){};
    public EmailAlertObserver(String email, StockObservable observable){
        this.email = email;
        this.observable = observable;
    }
    @Override
    public void update() {
        sendEmail(email,"new Stock is available hurry up !! ");
    }
    public void sendEmail(String email, String msg){
        System.out.println("Mail sent to "+ email);
    }
}
