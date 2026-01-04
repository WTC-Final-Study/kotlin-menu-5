package menu.controller

import menu.constant.message.InputMessage
import menu.constant.message.OutputMessage
import menu.model.Coach
import menu.view.InputView
import menu.view.OutputView

class MenuController {

    fun run() {
        OutputView.print(OutputMessage.START.toString())
        val coaches = readCoaches()
    }

    private fun readCoaches(): List<Coach> {
        InputView.input(InputMessage.COACH.toString())
        return mutableListOf<Coach>()
    }
}