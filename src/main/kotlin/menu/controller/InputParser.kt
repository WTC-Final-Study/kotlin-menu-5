package menu.controller

import menu.constants.ErrorType

object InputParser {

    fun parseName(input: String): List<String> {
        require(input.isNotBlank()) { ErrorType.INVALID_FORMAT }
        val names = input.split(",").map { it.trim() }

        require(names.size == names.distinct().size) { ErrorType.DUPLICATED_NAME }
        require(names.size in 2..5) { ErrorType.OUT_OF_RANGE_COACH }
        require(names.all { it.length in 2..4 }) { ErrorType.OUT_OF_RANGE_NAME }

        return names
    }

    fun parseMenu(input: String): List<String> {
        if (input.isBlank()) return emptyList()
        val menus = input.split(",").map { it.trim() }
        require(menus.size in 0..2) { ErrorType.OUT_OF_RANGE_MENU }
        require(menus.size == menus.distinct().size) { ErrorType.DUPLICATED_MENU }
        return menus
    }
}
