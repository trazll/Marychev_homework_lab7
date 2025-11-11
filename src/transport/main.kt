package transport

fun main() {
    val transports: List<Transport> = listOf(
        Horse("Лошадь"),
        Dragon("Дракон"),
        Boat("Лодка"),
        Teleport("Телепорт")
    )
    for (t in transports) {
        t.describe()
        t.move()
        t.specialAbility()
    }
}