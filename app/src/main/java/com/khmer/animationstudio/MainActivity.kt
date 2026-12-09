
package com.khmer.animationstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AnimationStudio() }
    }
}

@Composable
fun AnimationStudio() {
    var story by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("រង់ចាំបង្កើតរឿង") }

    MaterialTheme(colorScheme = darkColorScheme()) {
        Column(
            Modifier.fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(Icons.Default.Movie, null, tint = Color(0xFFFFC45C))
            Text("2D Animation Studio Pro", fontSize = 23.sp)
            Text("AI Chinese 2D Animation", color = Color(0xFFFFC45C))

            OutlinedTextField(
                value = story,
                onValueChange = { story = it },
                label = { Text("សរសេរគំនិតសាច់រឿង") },
                placeholder = { Text("រឿងចិនបែបសងសឹក...") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    status = if (story.isBlank())
                        "សូមបញ្ចូលសាច់រឿងជាមុន"
                    else
                        "បានទទួលសាច់រឿង។ រង់ចាំភ្ជាប់ AI Backend"
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.AutoAwesome, null)
                Spacer(Modifier.width(8.dp))
                Text("បង្កើតរឿងដោយ AI")
            }

            Text("ជំហានផលិតជីវចល")
            Text("① សរសេរសាច់រឿង")
            Text("② បង្កើតតួអង្គ 2D")
            Text("③ បង្កើតឈុតឆាក")
            Text("④ បង្កើតចលនា និងសំឡេងខ្មែរ")
            Text("⑤ នាំចេញវីដេអូ MP4")

            Text("ស្ថានភាព៖ $status")
        }
    }
}
