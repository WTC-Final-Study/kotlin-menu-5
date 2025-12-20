package menu.message

enum class InputMessage(val text: String) {
    COACH("코치의 이름을 입력해 주세요. (, 로 구분)"),
    NO_MENU("(이)가 못 먹는 메뉴를 입력해 주세요");

    override fun toString(): String {
        return text
    }

    fun noMenu(name: String): String {
        return "$name$NO_MENU"
    }
}