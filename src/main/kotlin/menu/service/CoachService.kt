package menu.service

import menu.model.Coach

object CoachService {
    val coaches = mutableListOf<Coach>()

    fun initCoaches(inputCoaches: String) {
        val splitCoaches = inputCoaches.split(",").map { it.trim() }
        splitCoaches.forEach { coach ->
            coaches.add(Coach(coach))
        }
    }

    fun getAllCoaches() = coaches
}