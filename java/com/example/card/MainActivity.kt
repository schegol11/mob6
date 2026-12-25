package com.example.card

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.card.ui.theme.CardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StepsCard(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun StepsCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Шаги", fontSize = 18.sp, color = Color.Gray)
            Spacer(Modifier.height(8.dp))
            Text("8,542", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
            Spacer(Modifier.height(8.dp))
            Text("+12%", fontSize = 18.sp, color = Color(0xFF00E64D))
            Spacer(Modifier.height(16.dp))

            Box(Modifier.fillMaxWidth().height(5.dp).background(Color.Gray)) {
                Box(Modifier.fillMaxWidth(0.75f).fillMaxHeight().background(Color(0xFFFFBB33)))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StepsCardPreview() {
    CardTheme {
        StepsCard()
    }
}