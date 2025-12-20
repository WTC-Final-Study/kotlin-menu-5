package menu.service

import menu.model.Coach

object CoachService {
    
    fun parseCoach(coaches: String): MutableMap<String, List<String>> {
        val result = mutableMapOf<String, List<String>>()
        coaches.split(",").map { it.trim() }
            .forEach { coach ->
                result[coach] = listOf()
            }
        return result
    }
}