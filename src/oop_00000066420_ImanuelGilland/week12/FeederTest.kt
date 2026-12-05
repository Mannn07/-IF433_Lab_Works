package oop_00000066420_ImanuelGilland.week12

fun main() {
    check(runCatching { dispenseKibble(80, 50, false) }.exceptionOrNull() is FoodEmptyException)
    check(runCatching { dispenseKibble(30, 1000, true) }.exceptionOrNull() is DispenserJamException)
    check(runCatching { dispenseKibble(0, 50, false) }.exceptionOrNull() is IllegalArgumentException)
    check(dispenseKibble(30, 1000, false) == 970)
    check(dispenseKibble(50, 50, false) == 0)
    check(divide(10, 0) == -1)
    check(divide(10, 2) == 5)
    println("7 checks passed")
}
