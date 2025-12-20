package menu.service

import menu.model.Coach

object CoachService {

    private lateinit var coaches: MutableList<Coach>

    init {
        initCoaches()
    }

    fun getCoaches() = coaches

    private fun initCoaches() {
        coaches = mutableListOf()
    }

    fun addCoach(inputCoaches: String) {
        inputCoaches.split(",").map { it.trim() }
            .forEach { name ->
                coaches.add(Coach(name = name))
            }
    }

    fun setNoMenuPerCoach(coach: Coach, noMenus: String) {
        val parseNoMenus = if (noMenus.isEmpty()) emptyList()
        else noMenus.split(",").map { it.trim() }
        coach.noMenu = parseNoMenus
    }

    fun isDuplicateMenu(coach: Coach, menu: String): Boolean {
        return coach.menus.contains(menu)
    }

    fun addMenuInCoach(coach: Coach, menu: String) {
        val coachIndex = coaches.indexOf(coach)
        val currentMenu = coach.menus
        currentMenu.add(menu)
        coaches[coachIndex] = Coach(
            name = coach.name,
            noMenu = coach.noMenu,
            menus = currentMenu
        )
    }
}