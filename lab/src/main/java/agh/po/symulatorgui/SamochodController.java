package agh.po.symulatorgui;


import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import agh.po.symulator.Pozycja;
import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.application.Platform;
import agh.po.symulator.SamochodListener;

public class SamochodController implements SamochodListener {

    @FXML private TextField modelTextField;
    @FXML private TextField rejestracjaTextField;
    @FXML private TextField wagaTextField;
    @FXML private TextField predkoscTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;

    @FXML private TextField nazwaSkrzyniTextField;
    @FXML private TextField biegTextField;
    @FXML private Button biegUpButton;
    @FXML private Button biegDownButton;

    @FXML private TextField nazwaSilnikaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button gazUpButton;
    @FXML private Button gazDownButton;

    @FXML private TextField stanSprzeglaTextField;
    @FXML private Button wcisnijSprzegloButton;
    @FXML private Button zwolnijSprzegloButton;

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button dodajAutoButton;
    @FXML private Button usunAutoButton;

    @FXML private ImageView carImageView;
    @FXML private Pane mapPane;


    private Samochod samochod;
    private Sprzeglo sprzeglo;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;

    public void init(Samochod samochod, Sprzeglo sprzeglo, Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.samochod = samochod;
        this.sprzeglo = sprzeglo;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = new Pozycja(10, 10); // startowa pozycja na mapie

        carComboBox.getItems().add(samochod);
        carComboBox.getSelectionModel().select(samochod);
        ustawAktywny(samochod);
    }

    @FXML
    public void initialize() {
        java.net.URL imgUrl = getClass().getResource("/images/car.png");
        if (imgUrl != null) {
            carImageView.setImage(new javafx.scene.image.Image(imgUrl.toExternalForm()));
            carImageView.setFitWidth(100);
            carImageView.setPreserveRatio(true);
        } else {
            System.out.println("BŁĄD: Nie znaleziono pliku /images/car.png!");
        }

        // Podpięcie zdarzeń do przycisków
        wlaczButton.setOnAction(e -> {
            samochod.wlacz();
        });
        wylaczButton.setOnAction(e -> {
            samochod.wylacz();
        });

        biegUpButton.setOnAction(e -> {
            try {
                samochod.zwiekszBieg();
            } catch (IllegalStateException ex) {
                System.out.println("Błąd: " + ex.getMessage());
            }
        });
        biegDownButton.setOnAction(e -> {
            try {
                samochod.zmniejszBieg();
            } catch (IllegalStateException ex) {
                System.out.println("Błąd: " + ex.getMessage());
            }
        });

        gazUpButton.setOnAction(e -> samochod.dodajGazu(500));
        gazDownButton.setOnAction(e -> samochod.ujmijGazu(500));

        wcisnijSprzegloButton.setOnAction(e -> samochod.wcisnijSprzeglo());
        zwolnijSprzegloButton.setOnAction(e -> samochod.zwolnijSprzeglo());


        dodajAutoButton.setOnAction(e -> {
            Sprzeglo s = new Sprzeglo("Luk", "Clutch");
            Silnik sil = new Silnik("Ford", "2.0", 6500);
            SkrzyniaBiegow skr = new SkrzyniaBiegow("ZF", "6MT", 6, s);
            Samochod nowy = new Samochod(sil, skr, s, "KR " + (1000 + carComboBox.getItems().size()), "Ford Focus", 1300, 210);

            carComboBox.getItems().add(nowy);
            carComboBox.getSelectionModel().select(nowy);
            ustawAktywny(nowy);
        });

        usunAutoButton.setOnAction(e -> {
            Samochod wybrany = carComboBox.getSelectionModel().getSelectedItem();
            if (wybrany != null) {
                carComboBox.getItems().remove(wybrany);
                carComboBox.getSelectionModel().selectFirst();
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
            }
        });

        mapPane.setOnMouseClicked(event -> {
            if (samochod != null) {
                Pozycja cel = new Pozycja(event.getX(), event.getY());
                samochod.jedzDo(cel);
            }
        });

        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));

        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

    }


    private void odswiezWidok() {
        if (samochod != null && samochod.getPozycja() != null) {
            carImageView.setTranslateX(samochod.getPozycja().getX());
            carImageView.setTranslateY(samochod.getPozycja().getY());
        }
        if (samochod == null) return;

        // Samochód
        modelTextField.setText(silnik != null ? silnik.getModel() : "");
        rejestracjaTextField.setText("ABC 1234"); // brak pola w modelu – przykładowa wartość
        wagaTextField.setText("1000"); // brak getWaga w modelu – przykładowa
        predkoscTextField.setText(String.valueOf(silnik.getObroty() / 100)); // uproszczenie

        // Skrzynia
        nazwaSkrzyniTextField.setText(skrzynia.getModel());
        biegTextField.setText(String.valueOf(skrzynia.getAktualnyBieg()));

        // Silnik
        nazwaSilnikaTextField.setText(silnik.getModel());
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));

        // Sprzęgło
        stanSprzeglaTextField.setText(sprzeglo.isWcisniete() ? "Wciśnięte" : "Zwolnione");

    }

    // Metoda do wywołania z zewnątrz
    public void aktualizujPozycje(double deltaX, double deltaY) {
        pozycja.aktualizujPozycje(deltaX, deltaY);
        odswiezWidok();
    }
    @Override
    public void update() {
        Platform.runLater(() -> odswiezWidok());
    }
    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) {
            samochod.removeListener(this);
        }
        samochod = nowy;
        if (samochod != null) {
            samochod.addListener(this);
        }
        odswiezWidok();
    }
}
