package com.example.dibujos.lessons.core

data class Circle(
    val pos: Vector2,
    val velocity: Vector2 = Vector2(500f, 500f),
    val radius: Float = 180f,
){
    fun movement(deltaTime: Float): Circle{
        return copy (
            pos = pos + velocity * deltaTime
        )
    }

    fun bounceOnEdges(width: Float, height: Float): Circle {
        var newVelocity = velocity

        if (pos.x + radius >= width && velocity.x > 0f ||
            pos.x - radius <= 0f && velocity.x < 0f
        ) {
            newVelocity = newVelocity.copy(x = -newVelocity.x)
        }

        if (pos.y + radius >= height && velocity.y > 0f ||
            pos.y - radius <= 0f && velocity.y < 0f
        ) {
            newVelocity = newVelocity.copy(y = -newVelocity.y)
        }

        return copy(velocity = newVelocity)
    }

    fun collision(index: Int, circles: List<Circle>): Circle {
        var newVelocity = velocity
        var newPos = pos

        for (i in circles.indices) {
            if (i == index) continue

            val other = circles[i]

            val difference = pos - other.pos
            val distance = difference.length()

            val minDistance = radius + other.radius

            if (distance < minDistance) {

                // Normal del choque
                val normal = difference * (1f / distance)

                // Sacar el círculo del overlap
                val overlap = minDistance - distance
                newPos = newPos + normal * overlap

                // Cambiar dirección
                newVelocity = Vector2(
                    -velocity.x,
                    -velocity.y
                )
            }
        }

        return copy(
            pos = newPos,
            velocity = newVelocity
        )
    }

}