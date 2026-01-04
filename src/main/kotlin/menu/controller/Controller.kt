package menu.controller

import menu.constants.ErrorType
import menu.domain.service.RecommendationService
import menu.view.InputView
import menu.view.OutputView

class Controller {
    lateinit var recommendationService: RecommendationService

    fun run() {
        OutputView.displayStart()
        val coaches = getCoaches()
        recommendationService = RecommendationService()

        val excludedFoodByCoaches = getExcludedFoodByCoaches(coaches)

        val result = recommendationService.getRecommendation(excludedFoodByCoaches)
        OutputView.displayResult(result)
        OutputView.displayEnd()
    }


    private fun getCoaches(): List<String> {
        OutputView.coachNamePrompt()
        return retryUntilValid {
            val input = InputView.read()
            InputParser.parseName(input)
        }
    }

    private fun getExcludedFoodByCoaches(coaches: List<String>): Map<String, List<String>> {
        return coaches.associateWith { coach ->
            val excludedFood = getExcludedFood(coach)
            excludedFood
        }
    }

    private fun getExcludedFood(name: String): List<String> {
        OutputView.cantEatPrompt(name)
        return retryUntilValid {
            val input = InputView.read()
            val menus = InputParser.parseMenu(input)
            recommendationService.validateExcludedFood(menus)
            menus
        }
    }

    private inline fun <T> retryUntilValid(block: () -> T): T {
        while (true) {
            try {
                return block()
            } catch (e: IllegalArgumentException) {
                OutputView.displayError(e.message ?: ErrorType.UNKNOWN.toString())
            }
        }
    }
}
