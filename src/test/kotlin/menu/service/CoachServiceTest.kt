package menu.service

import menu.model.CoachInfo
import menu.model.Menu
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CoachServiceTest {

    @Test
    fun `코치 금지 메뉴 배정`() {
        CoachService.initCoaches("가가,나나")
        CoachService.setBanMenus("가가", "우동")
        println(CoachService.getAllCoaches()["가가"])
        assertTrue (
            CoachService.getAllCoaches()["가가"]!!.banMenu.contains("우동")
        )
    }
}