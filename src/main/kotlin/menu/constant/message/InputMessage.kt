package menu.constant.message

enum class InputMessage(val text: String) {
    COACH("코치의 이름을 입력해 주세요. (, 로 구분)"),
    BAN_MENU("%s(이)가 못 먹는 메뉴를 입력해 주세요.");

    override fun toString(): String {
        return text
    }
}