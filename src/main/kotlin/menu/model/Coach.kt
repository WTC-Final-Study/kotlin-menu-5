package menu.model

data class Coach(
    val name: String,
    var noMenu: List<String> = listOf(),
    val menus: MutableList<String> = mutableListOf()
)
