package menu.service

import jdk.internal.vm.vector.VectorSupport.test
import menu.model.Coach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import kotlin.collections.listOf

class CoachServiceTest {

    @Test
    fun `코치의 못 먹는 메뉴가 정상적으로 저장된다`() {
        val expectedCoach = mutableListOf(
            Coach("가가"),
            Coach("나나")
        )

        CoachService.addCoach("가가,나나")
        CoachService.setNoMenuPerCoach(
            Coach(name = "나나"),
                ("김치찌개"))
        CoachService.setNoMenuPerCoach(
            Coach(name = "가가"),
            ""
        )

        assertEquals(expectedCoach, CoachService.getCoaches())
    }

    @Test
    fun `코치별 메뉴가 중복되지 않고 추첨된다`() {
        CoachService.getCoaches().forEach { coach ->
            val noMenu = coach.noMenu
            CategoryService.getCategorySchedule().forEach { category ->
                val menus = MenuService.getMenuInCategory(category)
                val filterMenus = MenuService.filterMenu(menus, noMenu)
                while(true) {
                    val randomMenu = MenuService.generateMenuSchedule(filterMenus)
                    if(!CoachService.isDuplicateMenu(coach ,randomMenu)) {
                        CoachService.addMenuInCoach(coach, randomMenu)
                        break
                    }
                }
            }
        }

        CoachService.getCoaches().forEach { coach ->
            assertEquals(coach.menus.toSet().size, coach.menus.size)
        }
    }
}