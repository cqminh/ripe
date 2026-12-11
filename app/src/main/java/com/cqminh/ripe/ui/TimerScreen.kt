package com.cqminh.ripe.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cqminh.ripe.ui.theme.RipeTheme

/**
 * Màn hình timer, hiện tại chỉ là giao diện TĨNH:
 * số liệu được truyền vào qua tham số, chưa có state hay đếm ngược.
 */
@Composable
fun TimerScreen(
    timeText: String,          // chữ hiển thị giữa vòng tròn, ví dụ "25:00"
    progress: Float,           // từ 0f (hết giờ) đến 1f (còn đầy)
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Tập trung",
            style = MaterialTheme.typography.titleLarge,
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Box giống div có position: relative, con được xếp CHỒNG lên nhau
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { progress },
                modifier = Modifier.size(260.dp),
                strokeWidth = 12.dp,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )
            Text(
                text = timeText,
                fontSize = 64.sp,
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(onClick = { /* Giai đoạn 2 */ }) {
                Text("Reset")
            }
            Button(onClick = { /* Giai đoạn 2 */ }) {
                Text("Start")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TimerScreenPreview() {
    RipeTheme {
        TimerScreen(timeText = "25:00", progress = 1f)
    }
}

@Preview(showBackground = true)
@Composable
fun TimerScreenHalfwayPreview() {
    RipeTheme {
        TimerScreen(timeText = "12:30", progress = 0.5f)
    }
}
