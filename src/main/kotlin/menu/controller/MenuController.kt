package menu.controller

import menu.constant.message.InputMessage
import menu.constant.message.OutputMessage
import menu.model.Coach
import menu.validator.InputValidator
import menu.view.InputView
import menu.view.OutputView
import java.lang.Exception

class MenuController {

    fun run() {
        OutputView.print(OutputMessage.START.toString())
        val inputCoaches = readCoaches()
    }

    private fun readCoaches(): String {
        while(true) {
            try {
                val inputCoaches = InputView.input(InputMessage.COACH.toString())
                InputValidator.validateCoaches(inputCoaches)
                return inputCoaches
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }
}