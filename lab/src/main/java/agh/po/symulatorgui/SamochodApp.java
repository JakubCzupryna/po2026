package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SamochodApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new
                FXMLLoader(getClass().getResource("samochod-view.fxml"));

        Scene scene = new Scene(loader.load(), 1000, 600);

        // Tworzenie modelu
        Sprzeglo sprzeglo = new Sprzeglo("Luk", "Clutch");
        Silnik silnik = new Silnik("Ford", "1.8",6000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "8HP", 6, sprzeglo);

        Samochod samochod = new Samochod(
                silnik,
                skrzynia,
                sprzeglo,
                "ABC 1234",          // nrRejest
                "Toyota Corolla",    // model
                1200,                // waga
                180                  // predkoscMax
        );

        // Pobranie kontrolera i inicjalizacja
        SamochodController controller = loader.getController();
        controller.init(samochod, sprzeglo, silnik, skrzynia);

        stage.setTitle("Symulator samochodu");
        stage.setScene(new Scene(loader.load(), 1000, 600));
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}