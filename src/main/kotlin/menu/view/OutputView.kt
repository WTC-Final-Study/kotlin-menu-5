package menu.view

import menu.constants.OutputMsg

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

    fun displayResult() {

    }

    fun displayError(message: String) {
        println(message)
    }
}
