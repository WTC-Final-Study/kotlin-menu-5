package menu.domain.service

import menu.constants.Constant
import menu.domain.model.Category
import menu.domain.model.Menu
import menu.domain.model.Result
import java.time.DayOfWeek

class RecommendationService(
    val menuBoard: Menu = Menu(),
    val recommend_days: List<DayOfWeek> = Constant.RECOMMEND_DAYS
) {
    fun validateExcludedFood(menus: List<String>) {
        require(menus.all { menuBoard.contains(it) })
    }

    fun getRecommendation(excludedFoodByCoaches: Map<String, List<String>>): Result {
        val categoryResult: MutableList<Category> = mutableListOf()
        val menuResult = excludedFoodByCoaches.keys.associateWith { mutableListOf<String>() }

        recommend_days.map {
            val category = getRandomCategory(categoryResult)
            categoryResult.add(category)
            excludedFoodByCoaches.forEach { (name, excludedFood) ->
                val menu = getRandomMenu(category, excludedFood, menuResult[name]!!)
                menuResult[name]!!.add(menu)
            }
        }
        return Result(categoryResult.map { it.label }, menuResult)
    }

    private fun getRandomCategory(categoryResult: List<Category>): Category {
        while (true) {
            val category = menuBoard.getRandomCategory()
            if (categoryResult.count { it == category } < 2) {
                return category
            }
        }
    }

    private fun getRandomMenu(category: Category, excludedFood: List<String>, menuResult: List<String>): String {
        while (true) {
            val menu = menuBoard.getRandomMenu(category)
            if (excludedFood.contains(menu) || menuResult.contains(menu)) continue
            return menu
        }
    }
}
