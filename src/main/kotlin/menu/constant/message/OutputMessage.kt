package menu.constant.message

enum class OutputMessage(val text: String) {
    START("점심 메뉴 추천을 시작합니다."),
    RESULT("메뉴 추천 결과입니다."),
    WEEKDAY("[ 구분 | 월요일 | 화요일 | 수요일 | 목요일 | 금요일 ]"),
    COMPLETE("추천을 완료했습니다.");

    override fun toString(): String {
        return text
    }
}