package artifact

class Weapon(
    name: String,
    power: Int,
    rarity: String,
    val damageType: String,
    val isTwoHanded: Boolean
) : MagicItem(name, power, rarity) {

    override fun describe() {
        super.describe()
        val handText = if (isTwoHanded) "Двуручное" else "Одноручное"
        println("  Тип урона: $damageType | $handText")
    }

    override fun use(): String {
        return "Наносит $damageType урон силой $power"
    }
}