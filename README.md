## Colisiones simple

When the user taps anywhere on the screen, we create a circle. To update its position, we multiply its velocity, measured in pixels per second, by deltaTime, measured in seconds.

```kotlin
position += velocity * deltaTime
```

<p align="center">
    <img
      src="./docs/videos/colisionSencilla.gif"
      alt="Colisión entre círculos"
      width="150"
    />
</p>
