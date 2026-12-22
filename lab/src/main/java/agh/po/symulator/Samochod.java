package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

// klasa agregująca komponenty:
public class Samochod extends Thread {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double waga;
    private double predkoscMax;
    private Pozycja pozycja = new Pozycja(10, 10);
    private volatile Pozycja cel;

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
        setDaemon(true);
        start();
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
            notifyListeners();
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
            notifyListeners();
        } else {
            System.out.println("Samochód już jest wyłączony.");
        }
    }

    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void zwiekszBieg() {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }
    public void zmniejszBieg() {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }
    public void dodajGazu(int zmienna) {
        silnik.zwiekszObroty(zmienna);
        notifyListeners();
    }
    public void ujmijGazu(int zmienna) {
        silnik.zmniejszObroty(zmienna);
        notifyListeners();
    }
    public void wcisnijSprzeglo() {
        sprzeglo.wcisnij();
        notifyListeners();
    }
    public void zwolnijSprzeglo() {
        sprzeglo.zwolnij();
        notifyListeners();
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public double getPredkosc() {
        if (!stanWlaczenia || sprzeglo.isWcisniete() || skrzynia.getAktualnyBieg() == 0) {
            return 0;
        }
        // Przykładowe wyliczenie prędkości na podstawie obrotów i biegu
        return (silnik.getObroty() / 100.0) * skrzynia.getAktualnyBieg();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przenies(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }
}
