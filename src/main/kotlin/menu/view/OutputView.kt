package menu.view

import menu.message.OutputMessage
import menu.model.Category

object OutputView {

    fun result(category: List<Category>) {
        println(OutputMessage.RESULT_TITLE.toString())
        println(OutputMessage.RESULT_WEEKDAY.toString())
        println(printCategory(category))
    }

    private fun printCategory(category: List<Category>): String {
        val result = StringBuilder()
        result.append("[ 구분 ")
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
}