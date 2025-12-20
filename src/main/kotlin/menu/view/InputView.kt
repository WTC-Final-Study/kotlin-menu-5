package menu.view

import camp.nextstep.edu.missionutils.Console
import menu.message.InputMessage

object InputView {

    fun input(text: String): String {
        println(text)
        return Console.readLine()
    }

    fun noMenuInput(coachName: String): String {
        println(InputMessage.NO_MENU.noMenu(coachName))
        return Console.readLine()
    }
}