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

    fun parseCoach(coaches: String): MutableMap<String, List<String>> {
        val result = mutableMapOf<String, List<String>>()
        coaches.split(",").map { it.trim() }
            .forEach { coach ->
                result[coach] = listOf()
            }
        return result
    }

    fun setNoMenuPerCoach(coach: Coach, noMenus: String) {
        val parseNoMenus = if (noMenus.isEmpty()) emptyList()
        else noMenus.split(",").map { it.trim() }
        coach.noMenu = parseNoMenus
    }
}