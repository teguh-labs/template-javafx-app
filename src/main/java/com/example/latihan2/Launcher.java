package com.example.latihan2;

import javafx.application.Application;

// Class Launcher ini fungsinya sebagai "pintu masuk utama" (gerbang depan) aplikasi.
// Sejak Java 11, class yang punya tulisan "extends Application" (kayak Main.java lo)
// sering error kalau dijalankan langsung karena aturan sistem module Java yang ketat.
// Jadi, class Launcher ini dibikin sebagai "jalur aman" biar aplikasinya bisa jalan mulus.
public class Launcher {
    // Ini adalah method psvm (public static void main) SATU-SATUNYA di project lo sekarang.
    // Sistem Java selalu nyari psvm pertama kali buat tahu dari mana program harus mulai jalan.
    public static void main(String[] args) {
        // Perintah di bawah ini ibarat nyuruh Java: 
        // "Tolong nyalain mesin JavaFX-nya, terus panggil class Main.class ya!"
        // Begitu baris ini dieksekusi, alur program bakal langsung pindah 
        // ke method start() yang ada di dalam file Main.java.
        Application.launch(Main.class, args);
    }
}
