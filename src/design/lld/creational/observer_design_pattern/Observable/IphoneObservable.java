package design.lld.creational.observer_design_pattern.Observable;

import design.lld.creational.observer_design_pattern.Observer.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;


public class IphoneObservable implements StockObservable{
    NotificationAlertObserver observer;
    int stockCount = 0;
    List<NotificationAlertObserver> observerlist = new ArrayList<>();



    @Override
    public void add(NotificationAlertObserver observer) {
        observerlist.add(observer);
    }
    @Override
    public void remove(NotificationAlertObserver observer){
            observerlist.remove(observer);
    }

    @Override
    public void setStockCount(int newStockAdded) {
        if(stockCount == 0){
            notifSubscribers();
        }
        stockCount += newStockAdded;

    }

    @Override
    public void notifSubscribers() {
        for(NotificationAlertObserver observer: observerlist){
            observer.update();
        }
    }

    @Override
    public int getStockCount() {
        return stockCount;
    }




}
