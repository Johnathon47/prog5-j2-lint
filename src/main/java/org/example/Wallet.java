package org.example;

public class Wallet {
    private String color;
    private int size;
    private double money;
    private boolean open;
    private boolean lost;

    public Wallet(String color, int size) {
        this.color = color;
        this.size = size;
        this.money = 0;
        this.open = false;
        this.lost = false;
    }

    public void addVola(double amount) {
        if(!open) {
            System.out.println("Wallet is closed.");
            return;
        }
        money += amount;
    }

    public double getVola() {
        return money;
    }

    public void open() {
        open = true;
    }

    public void close() {
        open = false;
    }

    public boolean isLost() {
        return lost;
    }

    public void setLost(boolean lost) {
        this.lost = lost;
    }

    public boolean chechVola() {
        return money > 0;
    }
}
