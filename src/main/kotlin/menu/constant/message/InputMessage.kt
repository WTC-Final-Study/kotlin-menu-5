package menu.constant.message

enum class InputMessage(val text: String) {
    COACH("코치의 이름을 입력해 주세요. (, 로 구분)");

    override fun toString(): String {
        return text
    }
}