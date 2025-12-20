package menu.service

import menu.model.Coach

object CoachService {

    private lateinit var coaches: MutableMap<String, MutableList<String>>

    init {
        initCoaches()
    }

    private fun initCoaches() {
        coaches = mutableMapOf()
    }

    fun addCoach(inputCoaches: String) {
        inputCoaches.split(",").map { it.trim() }
            .forEach { name ->
                coaches[name] = mutableListOf()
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
}