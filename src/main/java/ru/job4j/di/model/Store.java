package ru.job4j.di.model;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Store {

    private List<String> stores = new ArrayList<>();

    public void addStore(String store) {
        stores.add(store);
    }

    public List<String> getStores() {
        return stores;
    }

}
