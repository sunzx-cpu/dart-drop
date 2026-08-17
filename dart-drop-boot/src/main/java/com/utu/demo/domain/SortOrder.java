package com.utu.demo.domain;

import java.util.List;

public class SortOrder {

    private String sortDate;

    private List<OrderInvoice> orderInvoices;

    public String getSortDate() {
        return sortDate;
    }

    public void setSortDate(String sortDate) {
        this.sortDate = sortDate;
    }

    public List<OrderInvoice> getOrderInvoices() {
        return orderInvoices;
    }

    public void setOrderInvoices(List<OrderInvoice> orderInvoices) {
        this.orderInvoices = orderInvoices;
    }
}
