package menu.service

import menu.model.Coach

object CoachService {

    fun parseCoach(coaches: String): List<Coach> {
        val result = mutableListOf<Coach>()
        coaches.split(",").map { it.trim() }
            .forEach { coach ->
                result.add(Coach(name = coach))
            }
        return result
    }
}