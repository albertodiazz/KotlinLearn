package com.example.dibujos.lessons.core

import kotlin.math.sqrt

data class Vector2(
    val x : Float = 0.0f,
    val y : Float = 0.0f
){
    operator fun plus(other: Vector2) =
        Vector2(x + other.x, y + other.y)

    operator fun times(deltaTime: Float) =
        Vector2(x * deltaTime, y * deltaTime)

    operator fun minus(other: Vector2) =
        Vector2(x - other.x, y - other.y)

    fun length(): Float {
        return sqrt(x * x + y * y)
    }
}