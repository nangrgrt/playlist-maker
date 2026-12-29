package ru.yandex.practicum.playlistmaker.data.network

data class TrackDto(
    val id: Int,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long
)