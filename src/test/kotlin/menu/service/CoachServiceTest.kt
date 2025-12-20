package menu.service

import jdk.internal.vm.vector.VectorSupport.test
import menu.model.Coach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.collections.listOf

class CoachServiceTest {

    @Test
    fun `문자열로 입력된 코치 리스트가 list로 변환된다`() {
        val expectedCoach = mutableMapOf(
            "가가" to listOf<String>(),
            "나나" to listOf<String>(),
        )

        val test = CoachService.parseCoach("가가,나나")
        assertEquals(expectedCoach, test)
    }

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
}