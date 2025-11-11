package transport

class Dragon(
    name: String,
    speed: Int = 120,
    capacity: Int = 2
) : Transport(name, speed, capacity) {

    override fun move() {
        println("$name летит высоко над землёй")
    }

    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}