package com.schooltime.widget

data class Lesson(val name: String, val start: String, val end: String)

object Schedule {
    private val times = listOf(
        "09:00" to "09:45", "09:55" to "10:40", "10:55" to "11:40",
        "11:50" to "12:35", "12:45" to "13:30", "13:45" to "14:30",
        "14:40" to "15:25"
    )
    private val days = mapOf(
        1 to listOf("Алгебра","Английский","Химия","Русский","История","География","Физкультура"),
        2 to listOf("Обществознание","Литература","Физика","Геометрия","Китайский","Биология","Информатика"),
        3 to listOf("Русский","Литература","Алгебра","Статистика","История","Обществознание","Английский"),
        4 to listOf("Химия","Алгебра","Русский","Литература","Китайский","Биология"),
        5 to listOf("Геометрия","География","Физика","Физкультура","Английский")
    )
    fun lessons(day: Int): List<Lesson> = (days[day] ?: emptyList()).mapIndexed { i, name ->
        Lesson(name, times[i].first, times[i].second)
    }
}
