package com.example.latihan2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

// "extends Application" ini wajib ada, ini syarat mutlak biar Java tahu 
// kalau class ini adalah sebuah aplikasi visual/GUI JavaFX.
public class Main extends Application{

    // Method start() ini ibarat "psvm"-nya khusus buat tampilan grafis.
    // Parameter "Stage panggung" adalah bingkai luar atau "panggung" aplikasi lo.
    @Override
    public void start(Stage panggung) throws Exception {

        // 1. FXML Loader: Tugasnya nyari dan ngebaca file desain "layar_utama.fxml" 
        // yang biasanya lo bikin pakai aplikasi Scene Builder.
        // kata pemuat itu beda dengan pembuat!
        var pemuatDesignFxml = new FXMLLoader(Main.class.getResource("layar_utama.fxml"));

        // 2. Scene (Adegan): Kita masukin desain dari FXML tadi ke dalam sebuah Scene.
        // Angka 600, 400 itu ukuran awal aplikasinya (Lebar 600 pixel, Tinggi 400 pixel).
        var adeganPertama = new Scene(pemuatDesignFxml.load(), 600, 400);

        // 3. Setting Panggung (Stage):
        panggung.setTitle("Project dari Nol"); // Ngasih teks judul di pojok kiri atas aplikasi
        panggung.setScene(adeganPertama); // Masukin "adegan" yang udah kita bikin ke dalam panggung
        panggung.show(); // Perintah terakhir buat memunculkan aplikasinya ke layar laptop
    }

}


