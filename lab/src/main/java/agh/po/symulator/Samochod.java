package agh.po.symulator;

// klasa agregująca komponenty:
public class Samochod {
        private Silnik silnik;
        private SkrzyniaBiegow skrzynia;
        private boolean stanWlaczenia;



    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.stanWlaczenia = false;
    }

    public void wlacz() {
        if (!stanWlaczenia) {
            this.silnik.uruchom();
            this.stanWlaczenia = true;
            System.out.println("Samochód włączony.");
        } else {
            System.out.println("Samochód już jest włączony.");
        }
    }

    public void wylacz() {
        if (stanWlaczenia) {
            this.silnik.zatrzymaj();
            this.skrzynia.setAktualnyBieg(0);
            this.stanWlaczenia = false;
            System.out.println("Samochód wyłączony.");
        } else {
            System.out.println("Samochód już jest wyłączony.");
        }
    }
}
