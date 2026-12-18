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

interface PricingStrategy {
    val label: String
    fun calculate(price: Double): Double
}

class VipPricing : PricingStrategy {
    override val label = "VIP"
    override fun calculate(price: Double) = price * 0.90
}

class RegularPricing : PricingStrategy {
    override val label = "REGULAR"
    override fun calculate(price: Double) = price
}

class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
    fun processOrder(itemName: String, basePrice: Double, pricing: PricingStrategy) {
        val finalPrice = pricing.calculate(basePrice)

        println("Memproses pesanan $itemName seharga $finalPrice")
        repo.saveOrder(itemName, finalPrice, pricing.label)
        notifier.sendNotification(itemName)
    }
}

fun main() {
    val processor = SafeOrderProcessor(CsvOrderRepository(), EmailNotifier())
    processor.processOrder("Keyboard", 500000.0, RegularPricing())
    processor.processOrder("Mouse", 200000.0, VipPricing())
}
