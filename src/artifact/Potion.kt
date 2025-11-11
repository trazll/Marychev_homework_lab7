package artifact

class Potion(
    name: String,
    power: Int,
    rarity: String,
    val effectDuration: Int,
    val isConsumable: Boolean
) : MagicItem(name, power, rarity) {

    override fun describe() {
        super.describe()
        val type = if (isConsumable) "Одноразовое" else "Многоразовое"
        println("  Длительность: ${effectDuration}с | $type")
    }

    override fun use(): String {
        return if (isConsumable) {
            "Выпивает зелье. Эффект на $effectDuration секунд."
        } else {
            "Использует зелье. Эффект на $effectDuration секунд (можно использовать снова)."
        }
    }
}