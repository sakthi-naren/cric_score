package com.sakthi_naren.Data.dto;

import java.util.List;

public class Over {
    private int totalRunsInThisOver;
    private List<LegalDelivery> legalDeliveryList = new java.util.ArrayList<>();

    public List<LegalDelivery> getLegalDeliveryList() {
        return legalDeliveryList;
    }

    public void addLegalDelivery(LegalDelivery legalDelivery) {
        this.legalDeliveryList.add(legalDelivery);
    }
}
