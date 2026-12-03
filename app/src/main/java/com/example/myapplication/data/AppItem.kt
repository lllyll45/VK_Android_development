package com.example.myapplication.data

data class AppItem (
    val name: String,
    val description: String,
    val category: String
)

val mockAppsList = listOf(
    AppItem("Камера", "Снимает фото и видео в высоком качестве", "Мультимедиа"),
    AppItem("Заметки", "Быстрое сохранение идей и списков дел", "Продуктивность"),
    AppItem("Калькулятор", "Решение сложных математических задач", "Инструменты"),
    AppItem("Погода", "Прогноз погоды на неделю", "Погода"),
    AppItem("Музыка", "Плеер для прослушивания треков", "Мультимедиа"),
    AppItem("Галерея", "Просмотр фото и видео из памяти", "Мультимедиа")
)