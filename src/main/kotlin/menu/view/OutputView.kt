package menu.view

import menu.constant.Category
import menu.constant.message.OutputMessage
import menu.model.CoachInfo

object OutputView {

    fun print(text: String) {
        println(text)
    }

    fun printCategory(categories: List<Category>) {
        val result = StringBuilder()
        result.append("[ 카테고리 ")
        categories.forEach { category ->
            result.append("| ${category} ")
        }
        result.append("]")
        print(result.toString())
    }

    fun printCoachResult(coaches: Map<String, CoachInfo>) {
        coaches.forEach { coach ->
            val printLine = StringBuilder()
            printLine.append("[ ${coach.key} ")
            coach.value.menus.forEach { menu ->
                printLine.append("| $menu ")
            }
            printLine.append("]")
            println(printLine.toString())
        }
        println()
        println(OutputMessage.COMPLETE.toString())
    }
}