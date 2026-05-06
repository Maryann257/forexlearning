package com.maryann.myproject.ui.theme.screens.lessonscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maryann.myproject.ui.theme.MyProjectTheme
import kotlinx.coroutines.launch

data class UnitData(
    val title: String,
    val description: String,
    val color: Color,
    val lessons: List<LessonNodeData>
)

data class LessonNodeData(
    val title: String,
    val explanation: String,
    val isCompleted: Boolean = false,
    val isLocked: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonScreen(onBackClick: () -> Unit, onLessonSelect: (String) -> Unit) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var selectedLessonForExplanation by remember { mutableStateOf<LessonNodeData?>(null) }

    val units = remember {
        listOf(
            UnitData(
                "Unit 1: Preschool",
                "Learn the basics of Forex trading.",
                Color(0xFF58CC02), // Duolingo Green
                listOf(
                    LessonNodeData(
                        "What is Forex?",
                        "Forex (Foreign Exchange) is the global marketplace for exchanging national currencies against one another.",
                        true
                    ),
                    LessonNodeData(
                        "What is Traded?",
                        "In Forex, you are basically buying one currency and selling another at the same time. You trade 'Pairs'.",
                        true
                    ),
                    LessonNodeData(
                        "Buying and Selling",
                        "Trading involves speculating on the price movements. You buy (Long) if you think the price will rise, and sell (Short) if you think it will fall.",
                        true
                    ),
                    LessonNodeData(
                        "How to Profit",
                        "Profit is made from the difference between the price you enter a trade and the price you exit.",
                        true
                    ),
                    LessonNodeData(
                        "Pip and Lot Size",
                        "A Pip is the smallest unit of price change. A Lot is a unit measuring a transaction amount.",
                        false
                    )
                )
            ),
            UnitData(
                "Unit 2: Kindergarten",
                "Brokers and Analysis Types.",
                Color(0xFFCE82FF), // Duolingo Purple
                listOf(
                    LessonNodeData(
                        "Forex Brokers",
                        "A broker is an intermediary between you and the market. They provide the platform to execute trades.",
                        false,
                        false
                    ),
                    LessonNodeData(
                        "Three Types of Analysis",
                        "The three main ways to analyze the market are Technical, Fundamental, and Sentiment analysis.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Types of Charts",
                        "Line charts, Bar charts, and Candlestick charts are the most common ways traders visualize price action.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Market Sessions",
                        "Forex is open 24/5, divided into four major sessions: Sydney, Tokyo, London, and New York.",
                        false,
                        true
                    )
                )
            ),
            UnitData(
                "Unit 3: Elementary",
                "Support and Resistance.",
                Color(0xFF1CB0F6), // Duolingo Blue
                listOf(
                    LessonNodeData(
                        "Support & Resistance",
                        "Support is a level where the price tends to find a floor. Resistance is a level where the price tends to find a ceiling.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Trend Lines",
                        "Lines drawn over pivot highs or under pivot lows to show the prevailing direction of price.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Channels",
                        "A price channel is a pair of parallel trend lines that act as support and resistance.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Candlestick Patterns",
                        "Specific shapes of candles that hint at future price direction like Doji, Hammers, or Engulfing patterns.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Fibonacci Retracement",
                        "A tool used to identify potential levels of support and resistance based on mathematical ratios.",
                        false,
                        true
                    )
                )
            ),
            UnitData(
                "Unit 4: Middle School",
                "Technical Indicators.",
                Color(0xFFFF9600), // Duolingo Orange
                listOf(
                    LessonNodeData(
                        "Moving Averages",
                        "An indicator that smooths out price action by filtering out the 'noise' from random short-term price fluctuations.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "RSI Indicator",
                        "Relative Strength Index measures the speed and change of price movements to identify overbought or oversold conditions.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "MACD",
                        "Moving Average Convergence Divergence shows the relationship between two moving averages of a security’s price.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Bollinger Bands",
                        "A volatility indicator consisting of a moving average and two trading bands above and below it.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Stochastic Oscillator",
                        "A momentum indicator comparing a particular closing price to a range of its prices over a certain period of time.",
                        false,
                        true
                    )
                )
            ),
            UnitData(
                "Unit 5: High School",
                "Risk Management.",
                Color(0xFFFF4B4B), // Duolingo Red
                listOf(
                    LessonNodeData(
                        "Stop Loss & Take Profit",
                        "Stop Loss closes a trade to limit losses. Take Profit closes a trade when a certain profit level is reached.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Risk to Reward Ratio",
                        "The measure of how much you are willing to risk for every dollar you expect to gain.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Position Sizing",
                        "Determining the number of units to trade based on your risk tolerance and account size.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Trading Plan",
                        "A comprehensive set of rules that governs your trading behavior and decision-making process.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Journaling",
                        "The process of recording your trades and the reasons behind them to improve your performance over time.",
                        false,
                        true
                    )
                )
            ),
            UnitData(
                "Unit 6: College",
                "Advanced Chart Patterns.",
                Color(0xFF2B70C9), // Deep Blue
                listOf(
                    LessonNodeData(
                        "Head and Shoulders",
                        "A reversal pattern that indicates a trend change from bullish to bearish or vice versa.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Double Tops/Bottoms",
                        "A pattern that signals a reversal after the price has tested a level twice without breaking through.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Wedges and Flags",
                        "Continuation patterns that represent a brief pause in a strong trend before it resumes.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Triangle Patterns",
                        "Patterns formed by converging trend lines, indicating a period of consolidation followed by a breakout.",
                        false,
                        true
                    )
                )
            ),
            UnitData(
                "Unit 7: University",
                "Trading Psychology.",
                Color(0xFFE4405F), // Pinkish Red
                listOf(
                    LessonNodeData(
                        "Emotional Control",
                        "Learning to trade without letting fear, greed, or hope interfere with your decisions.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Overtrading",
                        "The act of trading too frequently or with excessively large positions, often leading to poor results.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Developing Patience",
                        "Waiting for high-probability setups rather than forcing trades in a quiet market.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "FOMO Prevention",
                        "Avoiding the 'Fear Of Missing Out' which often leads traders to enter positions at the wrong time.",
                        false,
                        true
                    )
                )
            ),
            UnitData(
                "Unit 8: Master",
                "Institutional Concepts.",
                Color(0xFF1DA1F2), // Light Blue
                listOf(
                    LessonNodeData(
                        "Order Blocks",
                        "Areas where large institutional orders were placed, often serving as strong support or resistance.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Liquidity Grabs",
                        "Market movements designed to trigger stop losses of retail traders to fill institutional orders.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Fair Value Gaps",
                        "Imbalances in the market where price moved so fast that it left 'holes' that are often filled later.",
                        false,
                        true
                    ),
                    LessonNodeData(
                        "Market Structure Shift",
                        "A change in the pattern of higher highs/lows or lower highs/lows signaling a possible trend change.",
                        false,
                        true
                    )
                )
            )
        )
    }

    // Pre-calculate indices for scrolling to each unit header
    val unitStartIndices = remember(units) {
        val indices = mutableListOf<Int>()
        var currentIdx = 0
        units.forEach { unit ->
            indices.add(currentIdx)
            currentIdx += 1 + unit.lessons.size + 1
        }
        indices
    }

    if (selectedLessonForExplanation != null) {
        AlertDialog(
            onDismissRequest = { selectedLessonForExplanation = null },
            title = {
                Text(
                    text = selectedLessonForExplanation!!.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.Black
                )
            },
            text = {
                Text(
                    text = selectedLessonForExplanation!!.explanation,
                    fontSize = 16.sp,
                    color = Color.DarkGray,
                    textAlign = TextAlign.Center
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val lessonTitle = selectedLessonForExplanation!!.title
                    selectedLessonForExplanation = null
                    onLessonSelect(lessonTitle)
                }) {
                    Text("START LESSON", fontWeight = FontWeight.Bold, color = Color(0xFF1CB0F6))
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedLessonForExplanation = null }) {
                    Text("CLOSE", fontWeight = FontWeight.Bold, color = Color.Gray)
                }
            },
            shape = RoundedCornerShape(16.dp),
            containerColor = Color.White
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("School of Pipsology", fontWeight = FontWeight.ExtraBold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            units.forEachIndexed { unitIndex, unit ->
                item {
                    DuolingoUnitHeader(unit)
                }
                itemsIndexed(unit.lessons) { index, lesson ->
                    DuolingoLessonButton(
                        lesson = lesson,
                        index = index,
                        unitColor = unit.color,
                        onLessonSelect = { selectedLessonForExplanation = it }
                    )
                }
                item {
                    if (unitIndex < units.size - 1) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Button(
                                onClick = {
                                    coroutineScope.launch {
                                        listState.animateScrollToItem(unitStartIndices[unitIndex + 1])
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth(0.85f)
                                    .height(56.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = units[unitIndex + 1].color
                                ),
                                shape = RoundedCornerShape(16.dp),
                                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                            ) {
                                Text(
                                    text = "CONTINUE TO UNIT ${unitIndex + 2}",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 16.sp,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Default.ArrowForward,
                                    contentDescription = null,
                                    tint = Color.White
                                )
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.height(100.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun DuolingoUnitHeader(unit: UnitData) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(unit.color)
            .padding(20.dp)
    ) {
        Column {
            Text(
                text = unit.title.uppercase(),
                color = Color.White.copy(alpha = 0.8f),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Text(
                text = unit.description,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun DuolingoLessonButton(
    lesson: LessonNodeData,
    index: Int,
    unitColor: Color,
    onLessonSelect: (LessonNodeData) -> Unit
) {
    // Zigzag logic: alternating horizontal offsets
    val horizontalOffset = when (index % 4) {
        0 -> 0.dp
        1 -> 40.dp
        2 -> 0.dp
        else -> (-40).dp
    }

    Column(
        modifier = Modifier
            .padding(vertical = 12.dp)
            .offset(x = horizontalOffset),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 3D-style button
        Box(
            modifier = Modifier
                .size(80.dp)
                .padding(bottom = 6.dp)
        ) {
            // Shadow Layer
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .offset(y = 6.dp)
                    .clip(CircleShape)
                    .background(if (lesson.isLocked) Color(0xFFBDBDBD) else unitColor.copy(alpha = 0.7f))
            )

            // Top Layer (Button)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(if (lesson.isLocked) Color(0xFFE5E5E5) else unitColor)
                    .clickable(enabled = !lesson.isLocked) { onLessonSelect(lesson) },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (lesson.isLocked) Icons.Default.Lock else Icons.Default.Star,
                    contentDescription = null,
                    tint = if (lesson.isLocked) Color(0xFFAFAFAF) else Color.White,
                    modifier = Modifier.size(40.dp)
                )

                if (lesson.isCompleted) {
                    CircularProgressIndicator(
                        progress = { 1f },
                        modifier = Modifier.size(80.dp),
                        color = Color(0xFFFFC800), // Duolingo Gold
                        strokeWidth = 6.dp,
                        trackColor = Color.Transparent
                    )
                }
            }
        }
        
        Text(
            text = lesson.title,
            modifier = Modifier.padding(top = 8.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = if (lesson.isLocked) Color.LightGray else Color(0xFF4B4B4B)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LessonScreenPreview() {
    MyProjectTheme {
        LessonScreen(onBackClick = {}, onLessonSelect = {})
    }
}
