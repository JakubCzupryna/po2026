package agh.po.symulator;

public class Pozycja {
        private double x;
        private double y;

        public Pozycja(double x, double y) {
            this.x = x;
            this.y = y;
        }
    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

     //Zwraca pozycję jako String
    public String getPozycja() {return "Pozycja (x: " + x + ", y: " + y + ")";
    }

    public void przenies(double dt, double V, Pozycja cel) {
        //Obliczanie różnicy współrzędnych
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;

        //Obliczanie odległości do celu przez twierdzenie Pitagorasa
        double odleglosc = Math.sqrt(dx * dx + dy * dy);

        //obliczanie drogi, jaką pokona obiekt w tym kroku czasowym
        double droga = V * dt;

        //Sprawdzenie, czy w tym kroku dotrzemy do celu, czy go miniemy
        if (odleglosc <= droga || odleglosc == 0) {
            // Jeśli jesteśmy bardzo blisko lub droga jest większa niż dystans,
            // po prostu ustawiamy pozycję na cel żeby nie przeskoczyć
            this.x = cel.x;
            this.y = cel.y;
        } else {
            // Obliczam wektor jednostkowy (kierunek) i mnożę przez drogę
            // To daje przesunięcie (deltaX, deltaY) w tym kroku
            double deltaX = (dx / odleglosc) * droga;
            double deltaY = (dy / odleglosc) * droga;

            // aktualizacja pozycji
            this.aktualizujPozycje(deltaX, deltaY);
        }
    }
    public double getX() { return x; }
    public double getY() { return y; }

    public boolean rowna(Pozycja inna) {
        if (inna == null) return false;
        double eps = 1.0;
        return Math.abs(this.x - inna.x) < eps && Math.abs(this.y - inna.y) < eps;
    }
}
