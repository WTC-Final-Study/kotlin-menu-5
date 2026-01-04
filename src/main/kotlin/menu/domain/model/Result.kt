package menu.domain.model

data class Result(
    val categories: List<String>,
    val menusForCoach: Map<String, List<String>>
)
