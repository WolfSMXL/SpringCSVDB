package org.test.mdm.ro;


import java.util.Date;

public class Order {
    private int orderId;
    private String customerName;
    private Date orderDate;
    private int amount;
    private boolean vip;

    public Order(int orderId, String customerName, Date orderDate, int amount, boolean vip) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.amount = amount;
        this.vip = vip;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }
}
