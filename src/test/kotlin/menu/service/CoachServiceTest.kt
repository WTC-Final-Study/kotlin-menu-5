package menu.service

import menu.model.Coach
import menu.model.Menu
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CoachServiceTest {

    @Test
    fun `코치 금지 메뉴 배정`() {
        val coachA = Coach("가가")
        val expect = Coach("가가", listOf("우동"))
        CoachService.initCoaches("가가,나나")
        CoachService.setBanMenus(coachA, "우동")
        assertTrue(CoachService.getAllCoaches().contains(expect))
    }
}