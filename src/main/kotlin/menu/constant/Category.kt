package menu.constant

enum class Category(val id: Int, val text: String) {
    JAPAN(1, "일식"),
    KOREA(2, "한식"),
    CHINA(3, "중식"),
    ASIA(4, "아시안"),
    ITALIA(5, "양식");

    override fun toString(): String {
        return text
    }
}