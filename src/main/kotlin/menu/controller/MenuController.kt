package menu.controller

import menu.message.InputMessage
import menu.message.OutputMessage
import menu.service.MenuService
import menu.view.InputView

class MenuController {
    fun run() {
        val menuService = MenuService()
        inputCoachList()
    }

    private fun inputCoachList() {
        println(OutputMessage.START.toString())
        val coaches = InputView.input(InputMessage.COACH.toString())
    }
}