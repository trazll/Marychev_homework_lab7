package transport

class Horse(
    name: String,
    speed: Int = 60,
    capacity: Int = 1
) : Transport(name, speed, capacity) {

    override fun move() {
        println("$name скачет по равнинам")
    }

    override fun specialAbility() {
        println("$name может ускориться в бою")
    }
}