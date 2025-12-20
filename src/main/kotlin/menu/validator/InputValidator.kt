package menu.validator

import menu.message.ErrorMessage

object InputValidator {

    fun validateCoach(coaches: String) {
        require(coaches.contains(",")) { ErrorMessage.COACH_MIN.toString() }
        val splitCoach = coaches.split(",").map { it.trim() }
        require(splitCoach.size >= 2) { ErrorMessage.COACH_MIN.toString() }
        require(splitCoach.size <= 5) { ErrorMessage.COACH_MAX.toString() }
        require(splitCoach.size == splitCoach.toSet().size) { ErrorMessage.COACH_DUPLICATE.toString() }
        splitCoach.forEach { coach ->
            require(coach.length in 2..4) { ErrorMessage.COACH_NICKNAME.toString() }
        }
    }

    fun validateNoMenu(noMenus: String, allMenus: List<String>) {
        if (noMenus.isEmpty()) return
        val noMenuSplit = noMenus.split(",").map { it.trim() }
        require(noMenuSplit.size <= 2) { ErrorMessage.MENU_MAX.toString() }
        noMenuSplit.map { noMenu ->
            require(allMenus.contains(noMenu)) { ErrorMessage.MENU_NOT_EXIST.toString() }
        }
    }
}