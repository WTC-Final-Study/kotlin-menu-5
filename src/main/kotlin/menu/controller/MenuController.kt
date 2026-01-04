package menu.controller

import menu.constant.message.InputMessage
import menu.constant.message.OutputMessage
import menu.model.Coach
import menu.service.CategoryGenerator
import menu.service.CoachService
import menu.service.MenuService
import menu.validator.InputValidator
import menu.view.InputView
import menu.view.OutputView
import java.lang.Exception

class MenuController {

    fun run() {
        initCategoryAndMenu()
        OutputView.print(OutputMessage.START.toString())
        readCoaches()
        setBanMenus()
    }

    private fun initCategoryAndMenu() {
        CategoryGenerator.initCategory()
        MenuService.initMenus()
    }

    private fun readCoaches() {
        while (true) {
            try {
                val inputCoaches = InputView.input(InputMessage.COACH.toString())
                InputValidator.validateCoaches(inputCoaches)
                return CoachService.initCoaches(inputCoaches)
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }

    private fun setBanMenus() {
        val coaches = CoachService.getAllCoaches()
        coaches.forEach { coach ->
            setBanMenuPerCoach(coach)
        }
    }

    private fun setBanMenuPerCoach(coach: Coach) {
        val menus = MenuService.getAllMenus()
        while (true) {
            try {
                val banMenus = InputView.input(InputMessage.BAN_MENU.toString().format(coach.name))
                InputValidator.validateBanMenus(banMenus, menus)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}