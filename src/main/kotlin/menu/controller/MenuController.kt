package menu.controller

import menu.message.InputMessage
import menu.message.OutputMessage
import menu.model.Coach
import menu.service.CategoryService
import menu.service.CoachService
import menu.service.MenuService
import menu.validator.InputValidator
import menu.view.InputView
import menu.view.OutputView

class MenuController {
    fun run() {
        println(OutputMessage.START.toString())
        val coaches = inputCoaches()
        CoachService.addCoach(coaches)
        setNoMenu()
        setMenu()
        OutputView.result(CategoryService.getCategorySchedule())
        OutputView.menuPerCoach(CoachService.getCoaches())
    }

    private fun inputCoaches(): String {
        while (true) {
            try {
                val coaches = InputView.input(InputMessage.COACH.toString())
                InputValidator.validateCoach(coaches)
                return coaches
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun setNoMenu() {
        CoachService.getCoaches().forEach { coach ->
            val noMenu = inputNoMenu(coach.name)
            CoachService.setNoMenuPerCoach(coach, noMenu)
        }
    }

    private fun inputNoMenu(name: String): String {
        while (true) {
            try{
                val input = InputView.noMenuInput(name.trim())
                InputValidator.validateNoMenu(input, MenuService.getAllMenus())
                return input
            }catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun setMenu() {
        CoachService.getCoaches().forEach { coach ->
            setMenuPerCoach(coach)
        }
    }

    private fun setMenuPerCoach(coach: Coach) {
        val noMenu = coach.noMenu
        CategoryService.getCategorySchedule().forEach { category ->
            val menus = MenuService.getMenuInCategory(category)
            val filterMenus = MenuService.filterMenu(menus, noMenu)
            while(true) {
                val randomMenu = MenuService.generateMenuSchedule(filterMenus)
                if(!CoachService.isDuplicateMenu(coach ,randomMenu)) {
                    CoachService.addMenuInCoach(coach, randomMenu)
                    break
                }
            }
        }
    }
}