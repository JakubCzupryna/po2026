package agh.po.symulator;

public class Silnik extends Komponent{
    private int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        if (obroty == 0) {
            this.obroty = 1100;
            System.out.println("Silnik uruchomiony, obroty: " + this.obroty);
        } else {
            System.out.println("Silnik pracuje.");
        }
    }

    public void zatrzymaj() {
        this.obroty = 0;
        System.out.println("Silnik zatrzymany.");
    }
    public void zwiekszObroty(int zmiana) {
        if (obroty > 0) {
            // Zabezpieczenie: jeśli zmiana jest ujemna, traktujemy ją jako 0 (lub można rzucić wyjątek)
            if (zmiana < 0) {
                System.out.println("Błąd: wartość zwiększenia nie może być ujemna.");
                return;
            }

            this.obroty += zmiana;

            // Zabezpieczenie przed przekroczeniem maksimum
            if (this.obroty > this.maxObroty) {
                this.obroty = this.maxObroty;
                System.out.println("Osiągnięto maksymalne obroty: " + this.obroty);
            } else {
                System.out.println("Obroty: " + this.obroty);
            }
        } else {
            System.out.println("Nie można zwiększyć obrotów - silnik wyłączony.");
        }
    }

    public void zmniejszObroty(int zmiana) {
        // Zabezpieczenie: jeśli zmiana jest ujemna, traktujemy ją jako 0
        if (zmiana < 0) {
            System.out.println("Błąd: wartość zmniejszenia nie może być ujemna.");
            return;
        }

        if (obroty > 0) {
            this.obroty -= zmiana;

            // Zabezpieczenie przed spadkiem poniżej minimum:
            if (this.obroty < 0) {
                this.obroty = 0;
                System.out.println("Silnik zatrzymany (obroty spadły do 0).");
            } else if (this.obroty < 1100) {
                this.obroty = 1100;
                System.out.println("Obroty na biegu jałowym: " + this.obroty);
            } else {
                System.out.println("Obroty: " + this.obroty);
            }
        } else {
            System.out.println("Silnik wyłączony.");
        }
    }
    public int getObroty() { return obroty; }
    public int getMaxObroty() { return maxObroty; }
}
