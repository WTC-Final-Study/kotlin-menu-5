package menu.controller

import menu.message.InputMessage
import menu.message.OutputMessage
import menu.service.MenuService
import menu.validator.InputValidator
import menu.view.InputView

class MenuController {
    fun run() {
        println(OutputMessage.START.toString())
        val menuService = MenuService()
        inputCoachList()
    }

    private fun inputCoachList() {
        while (true) {
            try {
                val coaches = InputView.input(InputMessage.COACH.toString())
                InputValidator.validateCoach(coaches)
            }catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}