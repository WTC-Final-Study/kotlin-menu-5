package menu.service

import camp.nextstep.edu.missionutils.Randoms
import menu.model.Category

object CategoryService {
    private lateinit var categorySchedule: MutableList<Category>

    init {
        initCategorySchedule()
    }

    fun getCategorySchedule() = categorySchedule

    fun initCategorySchedule(){
        categorySchedule = mutableListOf<Category>()
        setCategorySchedule()
    }

    fun setCategorySchedule() {
        val weekCategory = mutableListOf<Category>()
        repeat(5) {
            weekCategory.add(pickCategory(weekCategory))
        }
        categorySchedule = weekCategory
    }

    private fun pickCategory(weekCategory: MutableList<Category>): Category {
        while (true) {
            try {
                val category = Category.from(Randoms.pickNumberInRange(1, 5))
                require(checkCategoryCount(category, weekCategory) <= 1)
                return category
            } catch (e: Exception) {
            }
        }
    }

    private fun checkCategoryCount(category: Category, weekCategory: MutableList<Category>): Int {
        return weekCategory.filter { it.name == category.name }.count()
    }
}