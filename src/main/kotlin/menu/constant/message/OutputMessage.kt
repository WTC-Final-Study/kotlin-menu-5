package menu.constant.message

enum class OutputMessage(val text: String) {
    START("점심 메뉴 추천을 시작합니다.");

    override fun toString(): String {
        return text
    }
}