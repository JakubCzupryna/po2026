package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.aktualnyBieg = 0;
        this.sprzeglo = sprzeglo;
    }
    public void setAktualnyBieg(int bieg) {
        this.aktualnyBieg = bieg;
    }

    public void zwiekszBieg() {
        if (!sprzeglo.isWcisniete()) {
            // Rzucamy gotowy wyjątek
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
        } else {
            System.out.println("Osiągnięto maksymalny bieg");
        }
    }

    public void zmniejszBieg() {
        if (!sprzeglo.isWcisniete()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła");
        }

        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
        } else {
            System.out.println("Jesteś na biegu neutralnym (0)");
        }
    }
    public int getAktualnyBieg() { return aktualnyBieg; }
    public int getIloscBiegow() { return iloscBiegow; }
}

