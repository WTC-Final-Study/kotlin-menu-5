package menu.service

import camp.nextstep.edu.missionutils.Randoms
import menu.model.Category
import org.junit.jupiter.api.function.Executable

object CategoryService {
    private lateinit var categorySchedule: MutableList<Category>

    init {
        initCategorySchedule()
    }

    fun getCategorySchedule() = categorySchedule

    fun initCategorySchedule(){
        categorySchedule = mutableListOf<Category>()
    }

    fun setCategorySchedule() {
        val weekCategory = mutableListOf<Category>()
        repeat(5) {
            weekCategory.add(pickCategory())
        }
        categorySchedule = weekCategory
    }

    private fun pickCategory(): Category {
        while (true) {
            try {
                val category = Category.from(Randoms.pickNumberInRange(1, 5))
                require(checkCategoryCount(category) <= 1)
                return category
            } catch (e: Exception) {
            }
        }
    }

    private fun checkCategoryCount(category: Category): Int {
        return categorySchedule.filter { it.name == category.name }.count()
    }
}