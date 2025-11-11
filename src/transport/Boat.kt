package transport

class Boat(
    name: String,
    speed: Int = 30,
    capacity: Int = 5
) : Transport(name, speed, capacity) {

    override fun move() {
        println("$name плывёт по воде")
    }

    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озёрам")
    }
}