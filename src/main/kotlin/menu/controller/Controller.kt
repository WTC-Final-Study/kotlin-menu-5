package menu.controller

import menu.constants.ErrorType
import menu.view.InputView
import menu.view.OutputView

class Controller {

    fun run() {
        OutputView.displayStart()
        val coached = getCoaches()

    }


    private fun getCoaches(): List<String> {
        OutputView.coachNamePrompt()
        return retryUntilValid {
            val input = InputView.read()
            InputParser.parseName(input)
        }
    }

    private inline fun <T> retryUntilValid(block: () -> T): T {
        while (true) {
            try {
                return block()
            } catch (e: IllegalArgumentException) {
                OutputView.displayError(e.message ?: ErrorType.UNKNOWN.toString())
            }
        }
    }
}
