package menu.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CategoryServiceTest {

    @Test
    fun `랜덤으로 5개의 카테고리가 생성된다`() {
        CategoryService.setCategorySchedule()
        assertEquals(5, CategoryService.getCategorySchedule().size)
    }

    @Test
    fun `중복된 카테고리는 최대 2개까지 등록된다`() {
        CategoryService.setCategorySchedule()
        CategoryService.getCategorySchedule().forEach { it ->
            println(it.name)
        }
        val group = CategoryService.getCategorySchedule().groupingBy { it.name }.eachCount()
        group.values.forEach { count ->
            assertTrue(count <= 2)
        }
    }
}