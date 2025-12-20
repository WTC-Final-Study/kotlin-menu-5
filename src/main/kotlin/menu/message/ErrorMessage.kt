package menu.message

enum class ErrorMessage(val text: String) {
    COACH_MIN("코치는 최소 2명부터 입력해야 합니다."),
    COACH_MAX("코치는 최대 5명까지 입력해야 합니다."),
    COACH_DUPLICATE("중복된 코치 닉네임이 존재합니다."),
    COACH_NICKNAME("코치 닉네임은 2글자 ~ 4글자 범위 내에서만 가능합니다."),

    MENU_MAX("못 먹는 메뉴는 최대 2개까지 입력 가능합니다."),
    MENU_NOT_EXIST("메뉴가 존재하지 않습니다.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}