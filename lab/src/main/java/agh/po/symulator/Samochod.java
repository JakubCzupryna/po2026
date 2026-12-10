package agh.po.symulator;

// klasa agregująca komponenty:
public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double waga;
    private double predkoscMax;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo,
                    String nrRejest, String model, double waga, double predkoscMax) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.stanWlaczenia = false;
        this.nrRejest = nrRejest;
        this.model = model;
        this.waga = waga;
        this.predkoscMax = predkoscMax;
    }
    public String getNrRejest() { return nrRejest; }
    public String getModel() { return model; }
    public double getWaga() { return waga; }
    public double getPredkoscMax() { return predkoscMax; }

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
