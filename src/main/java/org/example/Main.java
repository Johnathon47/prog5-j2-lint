package org.example;

public class Main {
    public static void main(String[] args) {
        Wallet myWallet = new Wallet("Red", 20);

        myWallet.open();
        myWallet.addVola(50);

        System.out.println("Money inside Wallet: " + myWallet.getVola());
        System.out.println("Is wallet lost ? " + myWallet.isLost());
        System.out.println("Has money ? " +myWallet.chechVola());

        myWallet.close();
    }
}
