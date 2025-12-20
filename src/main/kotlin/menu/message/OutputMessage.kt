package menu.message

enum class OutputMessage(val text: String) {
    START("점심 메뉴 추천을 시작합니다.\n");

    override fun toString(): String {
        return text
    }
}