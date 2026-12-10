package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.application.Platform;

public class SamochodController {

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

    @FXML private TextField carComboBox;
    @FXML private Button dodajAutoButton;
    @FXML private Button usunAutoButton;

    @FXML private ImageView carImageView;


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
        //odświeżanie;
    }

    @FXML
    public void initialize() {
        // Podpięcie zdarzeń do przycisków
        wlaczButton.setOnAction(e -> {
            samochod.wlacz();
            //odświezanie;
        });
        wylaczButton.setOnAction(e -> {
            samochod.wylacz();
            //odświeżanie;
        });
}
