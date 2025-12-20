package menu.view

import menu.message.OutputMessage
import menu.model.Category
import menu.model.Coach

object OutputView {

    fun result(category: List<Category>) {
        println(OutputMessage.RESULT_TITLE.toString())
        println(OutputMessage.RESULT_WEEKDAY.toString())
        println(printCategory(category))
    }

    private fun printCategory(category: List<Category>): String {
        val result = StringBuilder()
        result.append("[ 카테고리 ")
        category.forEach {
            val translateCategory = translateCategory(it)
            result.append("| $translateCategory ")
        }
        result.append("]")
        return result.toString()
    }

    private fun translateCategory(category: Category): String {
        return when (category) {
            Category.JAPAN -> "일식"
            Category.KOREA -> "한식"
            Category.CHINA -> "중식"
            Category.ASIAN -> "아시안"
            Category.ITALIA -> "양식"
        }
    }

    fun menuPerCoach(coaches: List<Coach>) {
        val line = StringBuilder()
        coaches.forEach { coach ->
            line.append("[ ${coach.name} | ")
            val menus = coach.menus.joinToString(" | ")
            line.append(menus)
            line.append("]\n")
        }
        println(line.toString())
    }
}