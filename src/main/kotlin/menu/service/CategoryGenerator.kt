package menu.service

import camp.nextstep.edu.missionutils.Randoms
import menu.constant.Category

object CategoryGenerator {
    val categories = mutableListOf<Category>()

    fun initCategory() {
        while (categories.size < 5) {
            val randomId = Randoms.pickNumberInRange(1,5)
            if(canAddCategory(randomId)) {
                val category = Category.entries.first { it.id == randomId }
                categories.add(category)
            }
        }
    }

    private fun canAddCategory(id: Int): Boolean {
        return categories.count { it.id == id } < 2
    }
}