package com.atomicstudy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF10B981),
                    background = Color(0xFF121212),
                    surface = Color(0xFF1E1E1E)
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FocusScreen()
                }
            }
        }
    }
}

@Composable
fun FocusScreen() {
    var totalSeconds by remember { mutableIntStateOf(120) }
    var remainingSeconds by remember { mutableIntStateOf(120) }
    var isRunning by remember { mutableStateOf(false) }

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds--
        } else if (remainingSeconds == 0) {
            isRunning = false
        }
    }

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val formattedTime = String.format("%02d:%02d", minutes, seconds)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 32.dp)
        ) {
            Text(
                text = "AtomicStudy",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF10B981)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Shunchaki 2 daqiqa boshlang",
                fontSize = 15.sp,
                color = Color(0xFF9CA3AF)
            )
        }

        Text(
            text = formattedTime,
            fontSize = 76.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                ModeButton("2 daq", Modifier.weight(1f)) {
                    isRunning = false
                    totalSeconds = 120
                    remainingSeconds = 120
                }
                ModeButton("25 daq", Modifier.weight(1f)) {
                    isRunning = false
                    totalSeconds = 25 * 60
                    remainingSeconds = 25 * 60
                }
                ModeButton("50 daq", Modifier.weight(1f)) {
                    isRunning = false
                    totalSeconds = 50 * 60
                    remainingSeconds = 50 * 60
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { isRunning = !isRunning },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF10B981),
                    contentColor = Color.Black
                )
            ) {
                Text(
                    text = if (isRunning) "To‘xtatish" else "Boshlash",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            TextButton(
                onClick = {
                    isRunning = false
                    remainingSeconds = totalSeconds
                }
            ) {
                Text("Qayta boshlash", color = Color(0xFF9CA3AF))
            }
        }
    }
}

@Composable
fun ModeButton(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(44.dp),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(text = label, color = Color.White, fontSize = 14.sp)
    }
}
