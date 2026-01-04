package menu.controller

import menu.constants.ErrorType
import menu.view.OutputView

class Controller {

    fun run() {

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
