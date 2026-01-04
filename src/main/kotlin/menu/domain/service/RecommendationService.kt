package menu.domain.service

import menu.constants.ErrorType
import menu.domain.model.Menu

class RecommendationService(
    val menuBoard: Menu = Menu()
) {
    fun validateExcludedFood(menus: List<String>) {
        require(menus.all { menuBoard.contains(it) })
    }

}
