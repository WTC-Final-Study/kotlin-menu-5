package menu.model

data class Coach(
    val name: String,
    var banMenu: List<Menu> = listOf(),
    var menus: List<Menu> = listOf()
)
