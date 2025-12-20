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
        val allMenus = MenuService.getAllMenus()
        coaches.split(',').map { it.trim() }
            .forEach { coach ->
                val inputNoMenu = inputNoMenu(coach, allMenus)
            }
        return parseCoach
    }

    private fun inputNoMenu(coachName: String, menus: List<String>): String {
        while (true) {
            try{
                val inputNoMenu = InputView.noMenuInput(coachName)
                InputValidator.validateNoMenu(inputNoMenu, menus)
                return inputNoMenu.ifEmpty { "" }
            }catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun setNoMenuPerCoach(coachName: String, )
}