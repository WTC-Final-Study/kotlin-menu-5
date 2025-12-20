package menu.model

enum class Category(val number: Int) {
    JAPAN(1),
    KOREA(2),
    CHINA(3),
    ASIAN(4),
    ITALIA(5);

    companion object {
        fun from(number: Int): Category {
            return entries.firstOrNull { it.number == number }
                ?: throw IllegalArgumentException()
        }
    }
}