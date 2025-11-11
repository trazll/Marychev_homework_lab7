package artifact

fun main() {
    val items: List<MagicItem> = listOf(
        Weapon("Меч Огня", 150, "Epic", "огонь", true),
        Potion("Зелье Исцеления", 80, "Rare", 10, true),
        Relic("Камень Древних", 200, "Common", "эльфийское", 3),
        Potion("Эликсир Силы", 120, "Epic", 30, false)
    )
    for (item in items) {
        item.describe()
        println("${item.use()}")
    }
}