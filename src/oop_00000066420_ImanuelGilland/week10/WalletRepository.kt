package oop_00000066420_ImanuelGilland.week10

class WalletRepository<T> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> = items.toList()
}

// Hanya repository yang menyimpan tipe Named dapat memakai pencarian nama.
fun <T : Named> WalletRepository<T>.searchByName(name: String): List<T> {
    return getAll().filter { it.name.equals(name, ignoreCase = true) }
}
