package menu.service

import menu.model.CoachInfo

object CoachService {
    val coaches = mutableMapOf<String, CoachInfo>()

    fun initCoaches(inputCoaches: String) {
        val splitCoaches = inputCoaches.split(",").map { it.trim() }
        splitCoaches.forEach { coach ->
            coaches[coach] = CoachInfo()
        }
    }

    fun getAllCoaches() = coaches

    fun setBanMenus(name: String, menus: String) {
        if (menus.isNotEmpty()) {
            val banMenus = menus.split(",").map { it.trim() }
            coaches[name]!!.banMenu.addAll(banMenus)
        }
    }

    fun setMenuByWeek(name: String, menus: List<String>) {
        coaches[name]!!.menus.addAll(menus)
    }
}