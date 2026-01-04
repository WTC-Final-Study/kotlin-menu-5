package menu.validator

import menu.constant.message.ErrorMessage

object InputValidator {

    fun validateCoaches(input: String) {
        val splitInput = input.split(",")
        require(splitInput.size >= 2) { ErrorMessage.COACH_MIN.toString() }
        require(splitInput.size <= 5) { ErrorMessage.COACH_MAX.toString() }
        require(splitInput.all { it.length in 2..4 }) { ErrorMessage.COACH_NAME.toString() }
    }

    fun validateBanMenus(input: String, menus: List<String>) {
        if(!input.isEmpty()) {
            val splitInput = input.split(",")
            require(splitInput.size in 0..2) { ErrorMessage.MENU_SIZE.toString() }
            require(splitInput.all { menus.contains(it) }) { ErrorMessage.NO_EXIST_MENU.toString() }
        }
    }
}