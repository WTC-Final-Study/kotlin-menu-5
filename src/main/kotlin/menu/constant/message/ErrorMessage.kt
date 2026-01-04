package menu.constant.message

enum class ErrorMessage(val text: String) {
    COACH_MIN("코치는 최소 2명 이상 입력해야 합니다."),
    COACH_MAX("코치는 최대 5명 이하 입력해야 합니다."),
    COACH_NAME("코치 이름은 2글자 ~ 4글자 사이로 입력해야 합니다."),

    MENU_SIZE("금지 메뉴는 0개 ~ 2개 사이이어야 합니다."),
    NO_EXIST_MENU("존재하지 않는 메뉴가 포함되어 있습니다.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}