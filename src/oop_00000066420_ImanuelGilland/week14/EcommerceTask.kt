package oop_00000066420_ImanuelGilland.week14

import java.io.File

class BadOrderProcessor {
    // File, kalkulasi harga dan notifikasi ditangani oleh satu class.
    private val file = File("orders.csv")

    fun processOrder(itemName: String, basePrice: Double, customerType: String) {
        // OCP: setiap tipe pelanggan baru perlu ditambahkan di sini.
        val finalPrice = when (customerType) {
            "REGULAR" -> basePrice
            "VIP" -> basePrice * 0.90 // Diskon 10%
            else -> basePrice
        }

        println("Memproses pesanan $itemName seharga $finalPrice")

        // SRP dan DIP: logika pesanan bergantung langsung pada file dan email.
        file.appendText("$itemName,$finalPrice,$customerType\n")
        println("Email terkirim: Pesanan $itemName Anda telah dikonfirmasi!")
    }
}
