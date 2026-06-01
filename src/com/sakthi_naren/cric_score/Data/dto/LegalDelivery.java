package com.sakthi_naren.cric_score.Data.dto;

import java.util.ArrayList;
import java.util.List;

public class LegalDelivery {
    private int totalRuns;
    private final List<Delivery> deliveryList;

    public LegalDelivery() {
        this.totalRuns = 0;
        this.deliveryList = new ArrayList<Delivery>();
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public List<Delivery> getDeliveryList() {
        return deliveryList;
    }

    public void addDelivery(Delivery delivery) {
        this.deliveryList.add(delivery);
        this.totalRuns += delivery.getRuns();
    }
}
