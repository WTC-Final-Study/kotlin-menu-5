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
        val coaches = inputCoachList()
    }

    private fun inputCoachList(): MutableMap<String, List<String>> {
        while (true) {
            try {
                val coaches = InputView.input(InputMessage.COACH.toString())
                InputValidator.validateCoach(coaches)
                return setNoMenu(coaches)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun setNoMenu(coaches: String): MutableMap<String, List<String>> {
        val parseCoach = CoachService.parseCoach(coaches)
        coaches.split(',').map { it.trim() }
            .forEach { coach ->
                while (true) {
                    try{
                        val noMenu = InputView.noMenuInput(coach)
                        InputValidator.validateNoMenu(noMenu)
                    } catch (e: IllegalArgumentException) {
                        println(e.message)
                    }
                }
            }
        return parseCoach
    }
}