package com.sfedu.lab1_kotlin

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.sfedu.lab1_kotlin.ui.theme.DiceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DiceLayout()
                }
            }
        }
    }
}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun DiceLayout(modifier: Modifier = Modifier) {
    var topLeftDie by remember { mutableIntStateOf(1) }
    var topRightDie by remember { mutableIntStateOf(1) }
    var bottomLeftDie by remember { mutableIntStateOf(1) }
    var bottomRightDie by remember { mutableIntStateOf(1) }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val screenHeight = maxHeight
        val screenWidth = maxWidth

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(screenHeight * 0.10f)
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(screenWidth * 0.30f)
                        .height(screenHeight * 0.05f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.app_name),
                        color = Color.Red,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                }
            }

            DiceRow(
                leftDie = topLeftDie,
                rightDie = topRightDie,
                screenHeight = screenHeight,
                screenWidth = screenWidth,
                rowHeightFraction = 0.40f
            )

            DiceRow(
                leftDie = bottomLeftDie,
                rightDie = bottomRightDie,
                screenHeight = screenHeight,
                screenWidth = screenWidth,
                rowHeightFraction = 0.40f
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(screenHeight * 0.10f)
                    .background(Color.Black),
                contentAlignment = Alignment.BottomCenter
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(screenHeight * 0.07f)
                        .background(Color(0xFF2E7D32)),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = {
                            topLeftDie = (1..6).random()
                            topRightDie = (1..6).random()
                            bottomLeftDie = (1..6).random()
                            bottomRightDie = (1..6).random()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color.Red
                        ),
                        modifier = Modifier
                            .width(screenWidth * 0.50f)
                            .height(screenHeight * 0.05f)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(screenWidth * 0.40f)
                                .height(screenHeight * 0.03f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.thrown),
                                color = Color.Red,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DiceRow(
    leftDie: Int,
    rightDie: Int,
    screenHeight: androidx.compose.ui.unit.Dp,
    screenWidth: androidx.compose.ui.unit.Dp,
    rowHeightFraction: Float
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(screenHeight * rowHeightFraction)
    ) {
        DieQuadrant(
            dieValue = leftDie,
            screenHeight = screenHeight,
            screenWidth = screenWidth,
            modifier = Modifier
                .fillMaxHeight()
                .width(screenWidth * 0.50f)
        )
        DieQuadrant(
            dieValue = rightDie,
            screenHeight = screenHeight,
            screenWidth = screenWidth,
            modifier = Modifier
                .fillMaxHeight()
                .width(screenWidth * 0.50f)
        )
    }
}

@Composable
private fun DieQuadrant(
    dieValue: Int,
    screenHeight: androidx.compose.ui.unit.Dp,
    screenWidth: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(Color(0xFF1565C0)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(dieResource(dieValue)),
            contentDescription = "Die $dieValue",
            modifier = Modifier.size(
                width = screenWidth * 0.25f,
                height = screenHeight * 0.20f
            )
        )
    }
}

private fun dieResource(value: Int): Int {
    return when (value) {
        1 -> R.drawable.dice1
        2 -> R.drawable.dice2
        3 -> R.drawable.dice3
        4 -> R.drawable.dice4
        5 -> R.drawable.dice5
        else -> R.drawable.dice6
    }
}

@Preview(showBackground = true)
@Composable
fun DiceLayoutPreview() {
    DiceTheme {
        DiceLayout()
    }
}
