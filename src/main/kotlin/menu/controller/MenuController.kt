package menu.controller

import menu.constant.message.InputMessage
import menu.constant.message.OutputMessage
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
        setMenus()
        printResult()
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
            setBanMenuPerCoach(coach.key)
        }
    }

    private fun setBanMenuPerCoach(name: String) {
        val menus = MenuService.getAllMenus()
        while (true) {
            try {
                val banMenus = InputView.input(InputMessage.BAN_MENU.toString().format(name))
                InputValidator.validateBanMenus(banMenus, menus)
                return CoachService.setBanMenus(name, banMenus)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun setMenus() {
        val categories = CategoryGenerator.categories
        val coaches = CoachService.getAllCoaches()
        coaches.forEach { coach ->
            val menuByWeek = MenuService.setMenusByWeek(categories)
            CoachService.setMenuByWeek(coach.key, menuByWeek)
        }
    }

    private fun printResult() {
        OutputView.print(OutputMessage.RESULT.toString())
        OutputView.print(OutputMessage.WEEKDAY.toString())
        OutputView.printCategory(CategoryGenerator.categories)
        OutputView.printCoachResult(CoachService.getAllCoaches())
    }
}