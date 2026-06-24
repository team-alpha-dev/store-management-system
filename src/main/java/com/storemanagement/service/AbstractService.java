package com.storemanagement.service;

import java.util.ArrayList;
import java.util.List;

public class AbstractService implements Subject {
    private final List<Observer> observers=new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    // استفاده از پلی مورفیسم
    public void notifyObservers() {
        for (Observer observer : observers)
            observer.update();

    }
}
