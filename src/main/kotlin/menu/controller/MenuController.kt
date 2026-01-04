package menu.controller

import menu.message.OutputMessage
import menu.view.OutputView

class MenuController {

    fun run() {
        OutputView.print(OutputMessage.START.toString())
    }
}