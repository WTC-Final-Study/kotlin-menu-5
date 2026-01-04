package menu.constants

enum class ErrorType(val message: String) {
    INVALID_FORMAT("잘못된 형식입니다. 다시 입력해주세요."),
    DUPLICATED_NAME("중복된 이름이 있습니다. 다시 입력해주세요."),
    OUT_OF_RANGE_COACH("코치는 2 ~ 5명 입력 가능합니다. 다시 입력해주세요."),
    OUT_OF_RANGE_NAME("이름은 2 ~ 4글자만 입력 가능합니다. 다시 입력해주세요."),

    OUT_OF_RANGE_MENU("메뉴는 0 ~ 2개만 입력 가능합니다. 다시 입력해주세요."),
    DUPLICATED_MENU("중복된 메뉴가 있습니다. 다시 입력해주세요."),
    NON_EXIST_MENU("존재하지 않는 메뉴입니다. 다시 입력해주세요."),


    UNKNOWN("알 수 없는 에러입니다. 다시 입력해주세요.");

    override fun toString(): String {
        return "[ERROR] $message"
    }
}
