package agh.po.symulator;

public class Sprzeglo extends Komponent {
    private boolean stanSprzegla; // true = wciśnięte, false = zwolnione [cite: 107]

    public Sprzeglo(String producent, String model) {
        super(producent, model);
        this.stanSprzegla = false; // Domyślnie sprzęgło jest zwolnione

    }

    public void wcisnij() {
        this.stanSprzegla = true;
        System.out.println("Sprzęgło wciśnięte.");
    }
    public void zwolnij() {
        this.stanSprzegla = false;
        System.out.println("Sprzęgło zwolnione.");
    }

    public boolean isWcisniete() {
        return stanSprzegla;
    }
}
