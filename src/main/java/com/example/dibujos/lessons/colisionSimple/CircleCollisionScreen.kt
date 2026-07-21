package com.example.dibujos

import android.graphics.Paint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.dibujos.lessons.core.Circle
import com.example.dibujos.lessons.core.EventosTouch
import com.example.dibujos.lessons.core.Vector2
import com.example.dibujos.ui.theme.Pink80

class CircleCollisionScreen: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val controller = WindowCompat.getInsetsController(
            window,
            window.decorView
        )

        controller.hide(WindowInsetsCompat.Type.systemBars())

        setContent {
            CircleDraw()
        }
    }
}

@Composable
fun CircleDraw(
    modifier: Modifier = Modifier
) {

    var sizeCanvas by remember { mutableStateOf(IntSize.Zero) }
    var deltaTimeCompose by remember { mutableStateOf(0f) }
    var touchGesture by remember { mutableStateOf(EventosTouch())}

    var circleL = remember {
        mutableStateListOf(
            Circle(
                pos = Vector2(0.0f, 0.0f),
            )
        )
    }

    LaunchedEffect(Unit) {
        var previusTime = withFrameNanos { it }
        while (true) {
            withFrameNanos { currentTime ->
                var deltaTime = (currentTime - previusTime)/1e9f
                deltaTimeCompose = deltaTime

                // Movimiento
                if (previusTime != 0L){

                    for(index in circleL.indices){

                        circleL[index] = circleL[index]
                            .movement(deltaTime= deltaTime)
                            .bounceOnEdges(
                                sizeCanvas.width.toFloat(),
                                sizeCanvas.height.toFloat()
                            )
                            .collision(index,circleL)
                    }
                }
                previusTime = currentTime
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(
            modifier
                .background(color = Pink80)
                .fillMaxSize()
                .onSizeChanged { it ->
                    sizeCanvas = it
                }
                .pointerInput(Unit){
                    detectTapGestures { touchPosition ->
                        circleL.add(Circle(
                            pos = Vector2(touchPosition.x, touchPosition.y),
                        ))
                        touchGesture = touchGesture.copy(
                            touchPositionGesture = touchPosition
                        )
                    }
                }
        ) {
            drawIntoCanvas { canvas ->
                val paint = Paint(
                    Paint.ANTI_ALIAS_FLAG
                ).apply {
                    color = Color.Blue.toArgb()

                    setShadowLayer(
                        5.dp.toPx(), // desenfoque
                        0f,           // desplazamiento X
                        8.dp.toPx(),  // desplazamiento Y
                        0x66000000    // color de sombra
                    )
                }

                circleL.forEach { circle ->
                    canvas.nativeCanvas.drawCircle(
                        circle.pos.x,
                        circle.pos.y,
                        circle.radius,
                        paint
                    )
                }
            }
        }
        Column(modifier= Modifier
            .padding(vertical = 10.dp, horizontal = 10.dp)
            .background(Color(0x8F1a1a1a))
        ) {
            Text(
                text = "DeltaTime: %.4f s".format(deltaTimeCompose),
                color = Color.White
            )
            Text(
                text = "Frames: ${(1f/deltaTimeCompose).toInt()}",
                color = Color.White
            )
            Text(
                text = "TouchGesture: ${touchGesture.touchPositionGesture}",
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CircleCollisionDraw() {
    CircleDraw()
}