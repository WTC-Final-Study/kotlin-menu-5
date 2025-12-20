package menu.service

import menu.model.Coach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CoachServiceTest {

    @Test
    fun `문자열로 입력된 코치 리스트가 list로 변환된다`() {
        val expectedCoach = listOf(
            Coach("가가", listOf()),
            Coach("나나", listOf()),
        )

        val test = CoachService.parseCoach("가가,나나")
        assertEquals(expectedCoach, test)
    }
}