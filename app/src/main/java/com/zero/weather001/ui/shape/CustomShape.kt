package com.zero.weather001.ui.shape

import androidx.compose.foundation.shape.GenericShape

val TopWaveBarShape = GenericShape { size, _ ->

    val w = size.width
    val h = size.height

    fun x(v: Float) = v / 390f * w
    fun y(v: Float) = v / 89f * h

    moveTo(x(0f), y(0.615967f))

    cubicTo(
        x(76.0769f), y(16.5981f),
        x(127f), y(20.616f),
        x(127f), y(20.616f)
    )

    cubicTo(
        x(153.339f), y(22.6941f),
        x(168.554f), y(23.616f),
        x(195f), y(23.616f)
    )

    cubicTo(
        x(221.446f), y(23.616f),
        x(235.661f), y(22.6941f),
        x(262f), y(20.616f)
    )

    cubicTo(
        x(312.923f), y(16.5981f),
        x(390f), y(0.615967f),
        x(390f), y(0.615967f)
    )

    lineTo(x(390f), y(88.616f))
    lineTo(x(0f), y(88.616f))
    close()
}


val CurvedTopShape = GenericShape { size, _ ->

    val w = size.width
    val h = size.height

    fun x(v: Float) = v / 266f * w
    fun y(v: Float) = v / 100f * h

    moveTo(x(112f), y(0f))

    lineTo(x(154f), y(0f))

    cubicTo(
        x(186f), y(0f),
        x(195.501f), y(24.1398f),
        x(205.732f), y(48.6985f)
    )

    cubicTo(
        x(216.325f), y(74.1247f),
        x(227f), y(100f),
        x(262f), y(100f)
    )

    lineTo(x(4f), y(100f))

    cubicTo(
        x(39f), y(100f),
        x(49.6753f), y(74.1247f),
        x(60.2677f), y(48.6985f)
    )

    cubicTo(
        x(70.4988f), y(24.1398f),
        x(80f), y(0f),
        x(112f), y(0f)
    )

    close()
}