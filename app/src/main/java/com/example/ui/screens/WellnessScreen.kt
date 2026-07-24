package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.BreathingExerciseDialog
import com.example.ui.components.GroundingToolDialog
import com.example.ui.components.MoodLogDialog
import com.example.ui.viewmodel.MindCareViewModel

@Composable
fun WellnessScreen(viewModel: MindCareViewModel) {
    var showBreathingDialog by remember { mutableStateOf(false) }
    var showGroundingDialog by remember { mutableStateOf(false) }
    var showMoodDialog by remember { mutableStateOf(false) }

    var waterGlasses by remember { mutableIntStateOf(4) }
    var dailyWalkMinutes by remember { mutableIntStateOf(20) }
    var journalInput by remember { mutableStateOf("") }

    val journalEntries by viewModel.journalEntries.collectAsState()

    if (showBreathingDialog) {
        BreathingExerciseDialog(onDismiss = { showBreathingDialog = false })
    }
    if (showGroundingDialog) {
        GroundingToolDialog(onDismiss = { showGroundingDialog = false })
    }
    if (showMoodDialog) {
        MoodLogDialog(
            onDismiss = { showMoodDialog = false },
            onSaveMood = { mood, intensity, trigger, note ->
                viewModel.logMood(mood, intensity, trigger, note)
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Wellness & Daily Habits Dashboard",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Nurture your mental and physical health with small daily habits",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Interactive Habit Cards Grid
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { showMoodDialog = true },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "😊", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Mood Check-In", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Track feelings", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }

            Card(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { showBreathingDialog = true },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "🧘", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Breathing Exercise", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("4-7-8 Rhythm", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSecondaryContainer)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { showGroundingDialog = true },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "🌿", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Relaxation & Grounding", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("5-4-3-2-1 Sensory", fontSize = 11.sp, color = MaterialTheme.colorScheme.onTertiaryContainer)
                }
            }

            Card(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "😴", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Sleep Wind-Down", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Bedtime Routine", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hydration & Walk Trackers Row
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Hydration
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.WaterDrop,
                            contentDescription = "Hydration",
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("💧 Hydration Tracker", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("$waterGlasses / 8 Glasses Today", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Row {
                        IconButton(onClick = { if (waterGlasses > 0) waterGlasses-- }) {
                            Text("-", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                        IconButton(onClick = { waterGlasses++ }) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = "Add Water")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Walk
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.DirectionsWalk,
                            contentDescription = "Walk",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("🚶 Daily Walk Reminder", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("$dailyWalkMinutes Min Walk Done", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Row {
                        IconButton(onClick = { dailyWalkMinutes += 10 }) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = "Add Walk Time")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Daily Reflection Journal Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("📖 Daily Reflection Journal", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(
                    text = "Prompt: What is one small thing that brought you comfort today?",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = journalInput,
                    onValueChange = { journalInput = it },
                    placeholder = { Text("Write your thoughts here...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    maxLines = 4
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        if (journalInput.isNotBlank()) {
                            viewModel.saveJournalEntry("Comfort Today", journalInput)
                            journalInput = ""
                        }
                    },
                    modifier = Modifier.align(Alignment.End),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Save Reflection")
                }
            }
        }
    }
}
