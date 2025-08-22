package design.lld.creational.observer_design_pattern;

import design.lld.creational.observer_design_pattern.Observable.IphoneObservable;
import design.lld.creational.observer_design_pattern.Observable.StockObservable;
import design.lld.creational.observer_design_pattern.Observer.EmailAlertObserver;
import design.lld.creational.observer_design_pattern.Observer.MobileAlertObserver;
import design.lld.creational.observer_design_pattern.Observer.NotificationAlertObserver;

public class Store {
    public static void main(String[] args) {
        StockObservable iphoneStockObservable = new IphoneObservable();

        NotificationAlertObserver observer1 = new EmailAlertObserver("xyz@gmail.com",iphoneStockObservable);
        NotificationAlertObserver observer2 = new EmailAlertObserver("xyx@gmail.com",iphoneStockObservable);
        NotificationAlertObserver observer3 = new MobileAlertObserver("abc@gmail.com",iphoneStockObservable);

        iphoneStockObservable.add(observer1);
        iphoneStockObservable.add(observer2);
        iphoneStockObservable.add(observer3);

        iphoneStockObservable.setStockCount(100);
    }
}
