package ru.job4j.di.model;

import org.springframework.stereotype.Component;

@Component
public class StartUI {

    private Store store;

    public StartUI(Store store) {
        this.store = store;
    }

    public void addStore(String value) {
        store.addStore(value);
    }

    public void print() {
        store.getStores().forEach(System.out::println);
    }
}
