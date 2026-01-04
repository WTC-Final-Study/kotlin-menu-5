package menu.view

import menu.constants.OutputMsg
import menu.domain.model.Result

object OutputView {

    fun displayStart() {
        println(OutputMsg.START)
    }

    fun displayEnd() {
        println(OutputMsg.END)
    }

    fun coachNamePrompt() {
        println(OutputMsg.COACH_PROMPT)
    }

    fun cantEatPrompt(name: String) {
        println(OutputMsg.CANT_EAT_PROMPT.format(name))
    }

    fun displayResult(result: Result) {
        println(OutputMsg.RESULT_TITLE)
        println(OutputMsg.RESULT_DAY_OF_WEEK)
        println(OutputMsg.RESULT_CATEGORY.format(*result.categories.toTypedArray()))

        result.menusForCoach.forEach { (name, menus) ->
            println(OutputMsg.RESULT_MENU.format(name, *menus.toTypedArray()))
        }
    }

    fun displayError(message: String) {
        println(message)
    }
}
