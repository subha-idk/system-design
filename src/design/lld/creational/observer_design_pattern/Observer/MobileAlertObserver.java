package design.lld.creational.observer_design_pattern.Observer;

import design.lld.creational.observer_design_pattern.Observable.StockObservable;

public class MobileAlertObserver implements NotificationAlertObserver{
    String email;
    StockObservable observable;
    public MobileAlertObserver(String email, StockObservable observable){
        this.email = email;
        this.observable = observable;
    }
    @Override
    public void update() {
        System.out.println("notification send to mobile no link to "+email+ " id");
    }
}
