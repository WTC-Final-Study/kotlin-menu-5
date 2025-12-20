package menu.controller

import menu.message.InputMessage
import menu.message.OutputMessage
import menu.model.Coach
import menu.service.CoachService
import menu.service.MenuService
import menu.validator.InputValidator
import menu.view.InputView

class MenuController {
    fun run() {
        println(OutputMessage.START.toString())
        val menuService = MenuService()
        val coaches = inputCoachList()
    }

    private fun inputCoachList(): List<Coach> {
        while (true) {
            try {
                val coaches = InputView.input(InputMessage.COACH.toString())
                InputValidator.validateCoach(coaches)
                return CoachService.parseCoach(coaches)
            }catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}