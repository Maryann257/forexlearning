package com.maryann.myproject.ui.theme.screens.quizscreen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maryann.myproject.ui.theme.MyProjectTheme

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

@Composable
fun QuizScreen(onBackClick: () -> Unit) {
    val questions = remember {
        listOf(
            QuizQuestion(
                "What is the base currency in the EUR/USD pair?",
                listOf("EUR", "USD", "Both", "Neither"),
                0
            ),
            QuizQuestion(
                "What does 'Bullish' mean in trading?",
                listOf("Prices are falling", "Prices are rising", "Market is closed", "Market is flat"),
                1
            ),
            QuizQuestion(
                "Which analysis focuses on economic data like GDP?",
                listOf("Technical Analysis", "Fundamental Analysis", "Sentiment Analysis", "GDP Analysis"),
                1
            )
        )
    }

    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableIntStateOf(-1) }
    var hasChecked by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var isQuizFinished by remember { mutableStateOf(false) }

    val currentQuestion = if (currentQuestionIndex < questions.size) questions[currentQuestionIndex] else null

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.Default.Close, contentDescription = "Close", tint = Color(0xFFAFAFAF))
                }
                Spacer(modifier = Modifier.width(8.dp))
                LinearProgressIndicator(
                    progress = { if (questions.isNotEmpty()) (currentQuestionIndex).toFloat() / questions.size else 0f },
                    modifier = Modifier
                        .weight(1f)
                        .height(16.dp)
                        .clip(CircleShape),
                    color = Color(0xFF58CC02), // Duolingo Green
                    trackColor = Color(0xFFE5E5E5)
                )
            }
        },
        bottomBar = {
            if (!isQuizFinished && currentQuestion != null) {
                Column {
                    // Feedback Footer (Sliding)
                    AnimatedVisibility(
                        visible = hasChecked,
                        enter = slideInVertically(initialOffsetY = { it }),
                        exit = slideOutVertically(targetOffsetY = { it })
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(if (isCorrect) Color(0xFFD7FFB8) else Color(0xFFFFDFE0))
                                .padding(24.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(if (isCorrect) Color(0xFF58CC02) else Color(0xFFFF4B4B)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = if (isCorrect) Icons.Default.Check else Icons.Default.Close,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = if (isCorrect) "Excellent!" else "Correct answer:",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isCorrect) Color(0xFF58A700) else Color(0xFFEA2B2B)
                                    )
                                }
                                if (!isCorrect) {
                                    Text(
                                        text = currentQuestion.options[currentQuestion.correctAnswerIndex],
                                        modifier = Modifier.padding(start = 44.dp, top = 4.dp),
                                        fontSize = 18.sp,
                                        color = Color(0xFFEA2B2B),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // Bottom Button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Button(
                            onClick = {
                                if (!hasChecked) {
                                    hasChecked = true
                                    isCorrect = selectedOptionIndex == currentQuestion.correctAnswerIndex
                                    if (isCorrect) score++
                                } else {
                                    if (currentQuestionIndex < questions.size - 1) {
                                        currentQuestionIndex++
                                        selectedOptionIndex = -1
                                        hasChecked = false
                                    } else {
                                        isQuizFinished = true
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            enabled = selectedOptionIndex != -1,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (hasChecked) {
                                    if (isCorrect) Color(0xFF58CC02) else Color(0xFFFF4B4B)
                                } else {
                                    Color(0xFF58CC02)
                                },
                                disabledContainerColor = Color(0xFFE5E5E5)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                text = if (!hasChecked) "CHECK" else "CONTINUE",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (selectedOptionIndex == -1) Color(0xFFAFAFAF) else Color.White
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
        ) {
            if (!isQuizFinished && currentQuestion != null) {
                Text(
                    text = "SELECT THE CORRECT ANSWER",
                    color = Color(0xFF1CB0F6), // Duolingo Blue
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = currentQuestion.question,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF4B4B4B)
                )

                Spacer(modifier = Modifier.height(32.dp))

                Column(
                    modifier = Modifier.selectableGroup(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    currentQuestion.options.forEachIndexed { index, option ->
                        DuolingoOption(
                            text = option,
                            index = index,
                            isSelected = selectedOptionIndex == index,
                            hasChecked = hasChecked,
                            isCorrect = index == currentQuestion.correctAnswerIndex,
                            onClick = {
                                if (!hasChecked) {
                                    selectedOptionIndex = index
                                }
                            }
                        )
                    }
                }
            } else if (isQuizFinished) {
                ResultScreen(score, questions.size, onBackClick)
            }
        }
    }
}

@Composable
fun DuolingoOption(
    text: String,
    index: Int,
    isSelected: Boolean,
    hasChecked: Boolean,
    isCorrect: Boolean,
    onClick: () -> Unit
) {
    val borderColor = when {
        hasChecked && isSelected && isCorrect -> Color(0xFF58CC02)
        hasChecked && isSelected && !isCorrect -> Color(0xFFFF4B4B)
        isSelected -> Color(0xFF1CB0F6)
        else -> Color(0xFFE5E5E5)
    }

    val backgroundColor = when {
        isSelected -> if (hasChecked) borderColor.copy(alpha = 0.1f) else Color(0xFFDDF4FF)
        else -> Color.White
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !hasChecked, onClick = onClick)
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor,
        shadowElevation = if (isSelected && !hasChecked) 0.dp else 2.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .border(2.dp, borderColor, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = (index + 1).toString(),
                    fontWeight = FontWeight.Bold,
                    color = borderColor
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = text,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4B4B4B)
            )
        }
    }
}

@Composable
fun ResultScreen(score: Int, total: Int, onFinish: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Lesson Complete!",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFFFFC800) // Duolingo Gold
        )
        Spacer(modifier = Modifier.height(40.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ResultCard("SCORE", "$score/$total", Color(0xFF1CB0F6))
            ResultCard("XP", "${score * 10}", Color(0xFF58CC02))
        }

        Spacer(modifier = Modifier.height(64.dp))

        Button(
            onClick = onFinish,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF58CC02)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("CONTINUE", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
fun ResultCard(label: String, value: String, color: Color) {
    Card(
        modifier = Modifier.width(140.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(text = value, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 28.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun QuizScreenPreview() {
    MyProjectTheme {
        QuizScreen(onBackClick = {})
    }
}
