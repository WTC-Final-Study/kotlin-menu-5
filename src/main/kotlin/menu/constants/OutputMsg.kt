package menu.constants

enum class OutputMsg(val text: String) {
    COACH_PROMPT("코치의 이름을 입력해 주세요. (, 로 구분)"),
    CANT_EAT_PROMPT("%s(이)가 못 먹는 메뉴를 입력해 주세요."),

    RESULT_TITLE("메뉴 추천 결과입니다."),
    RESULT_DAY_OF_WEEK("[ 구분 | 월요일 | 화요일 | 수요일 | 목요일 | 금요일 ]"),
    RESULT_CATEGORY("[ 카테고리 | %s | %s | %s | %s | %s ]"),
    RESULT_MENU("[ %s | %s | %s | %s | %s | %s ]"),

    START("점심 메뉴 추천을 시작합니다."),
    END("추천을 완료했습니다.");

    fun format(vararg args: Any): String {
        return text.format(*args)
    }

    override fun toString(): String {
        return text
    }
}
