package menu.controller

import menu.constant.message.OutputMessage
import menu.view.OutputView

class MenuController {

    fun run() {
        OutputView.print(OutputMessage.START.toString())
    }
}