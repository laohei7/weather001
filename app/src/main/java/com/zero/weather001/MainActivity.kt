package com.zero.weather001

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import com.zero.weather001.ui.shape.CurvedTopShape
import com.zero.weather001.ui.shape.TopWaveBarShape
import com.zero.weather001.ui.theme.Weather001Theme
import com.zero.weather001.util.px
import com.zero.weather001.util.textPx

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Weather001Theme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(R.mipmap.bg),
                contentScale = ContentScale.Crop
            )
    ) {
        Image(
            painter = painterResource(R.mipmap.img_house),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 334.px())
                .width(390.px())
                .height(390.px()),
        )
        WeatherInfo()
        WeatherList()
        BottomBar()
    }
}

@Composable
fun BoxScope.BottomBar() {
    Box(
        Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .height(88.px())
            .clip(TopWaveBarShape)
            .border(
                1.px(),
                color = Color(0xFF7582F4).copy(0.5f),
                shape = TopWaveBarShape
            )
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF3A3A6A),
                        Color(0xFF25244C),
                    )
                )
            )
    )
    Box(
        Modifier
            .align(Alignment.BottomCenter)
            .width(258.px())
            .height(100.px())
            .clip(CurvedTopShape)
            .border(
                1.px(),
                color = Color(0xFF7582F4).copy(0.5f),
                shape = CurvedTopShape
            )
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF262C51),
                        Color(0xFF3E3F74),
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(58.px())
                .clip(CircleShape)
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 20.px(),
                        color = Color.White.copy(0.5f),
                        offset = DpOffset((-10).px(), (-10).px())
                    )
                ) // 导入依赖，新ide创建项目没有引入
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 20.px(),
                        color = Color(0xFF0D1431).copy(0.5f),
                        offset = DpOffset((10).px(), (10).px())
                    )
                )
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.White.copy(0.76f)
                        )
                    )
                )
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFF5F5F9),
                            Color(0xFFDADFE7)
                        )
                    )
                )
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xFFBBBFC7)
                        )
                    )
                )
                .border(
                    width = 1.px(),
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White,
                            Color(0xFFAEAEAE)
                        )
                    ),
                    shape = CircleShape
                )
                .innerShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = (0.5f).px(),
                        color = Color.White,
                        offset = DpOffset((1).px(), (1).px())
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.mipmap.icon_plus),
                contentDescription = null,
                modifier = Modifier.size(44.px())
            )
        }
    }
}

@Composable
fun BoxScope.WeatherList() {
    val data = remember {
        listOf(
            Triple("12 AM", R.mipmap.icon_moon_cloud_mid_rain, "19°"),
            Triple("Now", R.mipmap.icon_moon_cloud_mid_rain, "19°"),
            Triple("2 AM", R.mipmap.icon_moon_cloud_fast_wind, "19°"),
            Triple("3 AM", R.mipmap.icon_moon_cloud_mid_rain, "19°"),
            Triple("4 AM", R.mipmap.icon_moon_cloud_mid_rain, "19°"),
            Triple("5 AM", R.mipmap.icon_moon_cloud_fast_wind, "19°"),
            Triple("6 AM", R.mipmap.icon_moon_cloud_fast_wind, "19°"),
            Triple("7 AM", R.mipmap.icon_moon_cloud_fast_wind, "19°"),
        )
    }
    var currentIndex by remember { mutableIntStateOf(1) }
    Column(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .height(325.px())
            .paint(
                painter = painterResource(R.mipmap.modal_bg),
                contentScale = ContentScale.FillWidth
            )
    ) {
        Box(
            Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 8.px())
                .width(45.px())
                .height(5.px())
                .clip(CircleShape)
                .background(Color.Black.copy(0.3f))
        )
        Row(
            modifier = Modifier
                .padding(top = 12.px())
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "Hourly Forecast",
                fontSize = 15.textPx(),
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFEBEBF5).copy(0.6f)
            )
            Text(
                text = "Weekly Forecast",
                fontSize = 15.textPx(),
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFEBEBF5).copy(0.6f)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 8.px())
                .fillMaxWidth()
                .height(3.px())
                .background(Color.White.copy(0.1f))
                .background(
                    brush = Brush.horizontalGradient(
                        0.06f to Color.Transparent,
                        0.28f to Color.White,
                        0.47f to Color.Transparent
                    )
                )
        ) { }

        LazyRow(
            modifier = Modifier
                .padding(top = 20.px())
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.px())
        ) {
            item { Spacer(Modifier.width(8.px())) }
            itemsIndexed(data) { index, item ->
                val selected = index == currentIndex
                val animatedColor by animateColorAsState(
                    targetValue = if (selected) Color(0xFF48319D) else Color(0xFF48319D).copy(0.2f)
                )
                Column(
                    modifier = Modifier
                        .clip(CircleShape)
                        .border(
                            1.px(),
                            color = Color.White.copy(0.2f),
                            shape = CircleShape
                        )
                        .background(
                            color = animatedColor
                        )
                        .padding(vertical = 16.px(), horizontal = 8.px()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.px())
                ) {
                    Text(
                        text = item.first,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.textPx()
                    )
                    Image(
                        painter = painterResource(item.second),
                        contentDescription = null,
                        modifier = Modifier
                            .width(44.px())
                            .height(38.px())
                    )
                    Text(
                        text = item.third,
                        color = Color.White,
                        fontSize = 20.textPx()
                    )
                }
            }
            item { Spacer(Modifier.width(8.px())) }
        }
    }
}

@Composable
fun BoxScope.WeatherInfo() {
    Column(
        modifier = Modifier
            .align(Alignment.TopCenter)
            .padding(top = 98.px())
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.px())
    ) {
        Text(
            text = "Montreal",
            fontSize = 34.textPx(),
            color = Color.White
        )

        Text(
            text = "19°",
            fontSize = 96.textPx(),
            color = Color.White,
            fontWeight = FontWeight.Thin
        )

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = Color(0xFFEBEBF5).copy(0.6f)
                    )
                ) {
                    append("Mostly Clear")
                }
                append("\n")
                append("H:24°   L:18°")
            },
            fontSize = 20.textPx(),
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
    }
}