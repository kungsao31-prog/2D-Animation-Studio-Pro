package com.khmer.animationstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF151321)
private val Panel = Color(0xFF242137)
private val Gold = Color(0xFFE8B95B)
private val Cream = Color(0xFFFFF7E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudioScreen() }
    }
}

@Composable
fun StudioScreen() {
    var story by remember { mutableStateOf("") }
    var format by remember { mutableStateOf("9:16") }
    var status by remember { mutableStateOf("ត្រៀមបង្កើតរឿងថ្មី") }
    var showInfo by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Gold,
        onPrimary = Ink, onBackground = Cream, onSurface = Cream
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Movie, null, tint = Gold, modifier = Modifier.size(34.dp))
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("2D Animation Studio Pro", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Cream)
                        Text("AI Chinese Donghua • Khmer Studio", color = Gold, fontSize = 12.sp)
                    }
                }

                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("បង្កើតរឿងជីវចលថ្មី", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("សរសេរគំនិតរឿង ឬប្រធានបទដែលអ្នកចង់ឱ្យ AI បង្កើត។", color = Cream)
                        OutlinedTextField(
                            value = story, onValueChange = { story = it },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp),
                            placeholder = { Text("ឧ. ព្រះនាងម្នាក់ចេញដំណើរស្វែងរកដាវវេទមន្ត...") },
                            label = { Text("គំនិតសាច់រឿង") },
                            shape = RoundedCornerShape(14.dp)
                        )
                        Text("ទម្រង់វីដេអូ", color = Cream, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf("9:16", "16:9").forEach { option ->
                                FilterChip(
                                    selected = format == option,
                                    onClick = { format = option },
                                    label = { Text(option) },
                                    leadingIcon = if (format == option) ({ Icon(Icons.Default.Palette, null) }) else null
                                )
                            }
                        }
                        Button(
                            onClick = {
                                status = if (story.isBlank()) "សូមសរសេរគំនិតរឿងជាមុនសិន" else
                                    "បានទទួលគំនិតរឿង។ ត្រូវភ្ជាប់ AI Backend ដើម្បីបង្កើតសាច់រឿង និងវីដេអូពិត។"
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.AutoAwesome, null)
                            Spacer(Modifier.width(8.dp))
                            Text("បង្កើតរឿងដោយ AI")
                        }
                    }
                }

                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("ដំណើរការផលិត", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        listOf("១. AI សរសេរសាច់រឿង និងសន្ទនា", "២. បង្កើតតួអង្គ 2D Chinese Animation", "៣. បង្កើតរូបភាពតាមឈុតឆាក", "៤. បង្កើតចលនា និងសំឡេងខ្មែរ", "៥. រួមបញ្ចូល និងនាំចេញ MP4").forEach {
                            Text(it, color = Cream)
                        }
                    }
                }

                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF332B1D)), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(14.dp)) {
                        Text("ស្ថានភាព", color = Gold, fontWeight = FontWeight.Bold)
                        Text(status, color = Cream)
                    }
                }
                TextButton(onClick = { showInfo = true }) { Text("អំពីការភ្ជាប់ AI", color = Gold) }
                Text("កំណែគំរូ 0.1.0 • Android", color = Color.LightGray, fontSize = 11.sp)
            }
        }
    }
    if (showInfo) {
        AlertDialog(
            onDismissRequest = { showInfo = false },
            title = { Text("ការភ្ជាប់ AI") },
            text = { Text("កម្មវិធីគំរូនេះរៀបចំផ្ទាំង Android និងលំហូរការងារ។ ការបង្កើតរូបភាព ចលនា និងសំឡេងពិត ត្រូវការភ្ជាប់ AI Backend និងសេវាបង្កើតវីដេអូ។") },
            confirmButton = { TextButton(onClick = { showInfo = false }) { Text("យល់ព្រម") } }
        )
    }
}
