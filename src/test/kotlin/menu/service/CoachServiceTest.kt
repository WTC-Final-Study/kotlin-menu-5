package menu.service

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
}