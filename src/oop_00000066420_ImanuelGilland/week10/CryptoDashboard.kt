package oop_00000066420_ImanuelGilland.week10

fun main() {
    val coinRepo = WalletRepository<Coin>()

    coinRepo.add(Coin("BTC", 0.5))
    coinRepo.add(Coin("ETH", 2.0))
    coinRepo.add(Coin("USDT", 150.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())

    println("=== CRYPTO WALLET DASHBOARD ===")
    println("Status: ${response.status}")
    response.data.forEach { coin ->
        println("Koin: ${coin.name}, Saldo: ${coin.balance}")
    }

    val txRepo = WalletRepository<Transaction>()
    txRepo.add(Transaction("TX001", 0.1))
    txRepo.add(Transaction("TX002", 25.0))

    println("\n=== TRANSAKSI ===")
    txRepo.getAll().forEach { tx ->
        println("ID: ${tx.id}, Jumlah: ${tx.amount}")
    }

    val found = coinRepo.searchByName("btc")
    println("\nHasil pencarian BTC: $found")

    // Pengujian sederhana untuk model, repository, wrapper, dan pencarian.
    check(response.status == "200 OK")
    check(response.data.size == 3)
    check(found == listOf(Coin("BTC", 0.5)))
    check(coinRepo.searchByName("DOGE").isEmpty())
    check(txRepo.getAll() == listOf(Transaction("TX001", 0.1), Transaction("TX002", 25.0)))
    check(Box(100).value == 100)
    check(PairBox("Bitcoin", 65000).value == 65000)
    check(processData("Stable Coin") == "Stable Coin")
    check(MathBox(10.5, 20).sum() == 30.5)
    check(getMax(45, 90) == 90)
    println("Semua pengujian berhasil.")
}
