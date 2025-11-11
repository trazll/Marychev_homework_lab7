package transport

open class Transport
    (
    val name: String,
    val speed: Int,
    val capacity: Int
    ) {
    open fun describe() {
        println("Транспорт: $name | Скорость: $speed | Вместимость: $capacity")
    }

    open fun move() {
        println("")
    }

    open fun specialAbility() {
        println("")
    }
}