package design.lld.creational.observer_design_pattern.Observable;

import design.lld.creational.observer_design_pattern.Observer.NotificationAlertObserver;

public interface StockObservable {

    public void add(NotificationAlertObserver observer);
    public void remove(NotificationAlertObserver observer);
    public void setStockCount(int newStockAdded);
    public void notifSubscribers();
    public int getStockCount();
}
