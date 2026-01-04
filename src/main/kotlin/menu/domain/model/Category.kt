package menu.domain.model

enum class Category(val num: Int, val label: String) {
    JAPANESE(1, "일식"),
    KOREAN(2, "한식"),
    CHINESE(3, "중식"),
    ASIAN(4, "아시안"),
    WESTERN(5, "양식");

    companion object {
        fun from(num: Int): Category {
            return entries.find { it.num == num }
                ?: throw IllegalArgumentException("존재하지 않는 카테고리 입니다.")
        }
    }
}
