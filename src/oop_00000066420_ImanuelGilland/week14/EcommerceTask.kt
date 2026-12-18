package oop_00000066420_ImanuelGilland.week14

import java.io.File
import java.io.FileOutputStream

interface OrderRepository {
    fun saveOrder(itemName: String, finalPrice: Double, customerType: String)
}

class CsvOrderRepository(private val file: File = File("orders.csv")) : OrderRepository {
    override fun saveOrder(itemName: String, finalPrice: Double, customerType: String) {
        FileOutputStream(file, true).bufferedWriter().use { writer ->
            writer.write("${csvField(itemName)},$finalPrice,${csvField(customerType)}")
            writer.newLine()
        }
    }

    private fun csvField(value: String): String {
        if (value.none { it in ",\"\r\n" }) return value
        return "\"" + value.replace("\"", "\"\"") + "\""
    }
}

interface NotificationService {
    fun sendNotification(itemName: String)
}

class EmailNotifier : NotificationService {
    override fun sendNotification(itemName: String) {
        println("Email terkirim: Pesanan $itemName Anda telah dikonfirmasi!")
    }
}

class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
    fun processOrder(itemName: String, basePrice: Double, customerType: String) {
        val finalPrice = when (customerType) {
            "REGULAR" -> basePrice
            "VIP" -> basePrice * 0.90
            else -> basePrice
        }

        println("Memproses pesanan $itemName seharga $finalPrice")
        repo.saveOrder(itemName, finalPrice, customerType)
        notifier.sendNotification(itemName)
    }
}
