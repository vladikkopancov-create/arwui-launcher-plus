package com.zberix.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF0B1020)
private val Panel = Color(0xFF151D31)
private val Cyan = Color(0xFF35D6E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ZberixApp() }
    }
}

@Composable
fun ZberixApp() {
    var version by remember { mutableStateOf("1.20.1") }
    var ram by remember { mutableFloatStateOf(4f) }
    var status by remember { mutableStateOf("Готов к настройке") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Cyan,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            Modifier.fillMaxSize().background(Bg).verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("ZBERIX", color = Cyan, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Text("LAUNCHER", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Black)
            Text("Minecraft Java для Android", color = Color.LightGray)
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("ВЕРСИЯ ИГРЫ", color = Cyan, fontWeight = FontWeight.Bold)
                    listOf("1.20.1", "1.21.1", "1.21.4").forEach { v ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(selected = version == v, onClick = { version = v })
                            Text(v)
                        }
                    }
                    HorizontalDivider(color = Color.DarkGray)
                    Text("ОПЕРАТИВНАЯ ПАМЯТЬ: ${ram.toInt()} ГБ")
                    Slider(value = ram, onValueChange = { ram = it }, valueRange = 2f..8f, steps = 5)
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("МОДЫ", color = Cyan, fontWeight = FontWeight.Bold)
                    Text("Здесь будет установка Fabric и загрузка модпака.")
                    Text("Автоматическая установка модов пока не подключена.", color = Color.LightGray, fontSize = 12.sp)
                }
            }
            Button(
                onClick = { status = "Это демонстрационный интерфейс. Игровой движок ещё не подключён." },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Cyan, contentColor = Bg)
            ) { Text("ЗАПУСТИТЬ", fontWeight = FontWeight.Black) }
            Text(status, color = Color.LightGray, fontSize = 12.sp)
            Text("Прототип интерфейса • версия 0.1.0", color = Color.Gray, fontSize = 11.sp)
        }
    }
}
