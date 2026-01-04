package menu.constants

enum class ErrorType(val message: String) {

    UNKNOWN("알 수 없는 에러입니다. 다시 입력해주세요");

    override fun toString(): String {
        return "[ERROR] $message"
    }
}
