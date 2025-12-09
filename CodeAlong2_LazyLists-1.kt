// --------------------------------------------------------------
// CODE ALONG #2 – LazyColumn and Dynamic Lists in Compose
// --------------------------------------------------------------
// Goal: Master LazyColumn, dynamic list operations, and list state
// Run this file and follow the TODOs.

package com.example.statesandlistsapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Data class for our list items
data class Task(
    val id: Int,
    val title: String,
    val completed: Boolean = false
)

@Composable
fun LazyListCodeAlong() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "== Code Along #2: LazyColumn & Dynamic Lists ==",
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // State for our task list
        var tasks by remember {
            mutableStateOf(
                listOf(
                    Task(1, "Learn Compose States", false),
                    Task(2, "Master LazyColumn", false),
                    Task(3, "Build an app", false)
                )
            )
        }

        var newTaskText by remember { mutableStateOf("") }
        var nextId by remember { mutableStateOf(4) }

        // Input Section
        Text("-- Add New Task --", fontSize = 16.sp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // TODO 1: Create an OutlinedTextField for task input
            //         - value: newTaskText
            //         - onValueChange: update newTaskText
            //         - label: "New Task"
            //         - modifier: weight(1f) to fill available space
            OutlinedTextField(
                value = newTaskText,
                onValueChange = { newTaskText = it },
                label = { Text("New Task") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )

            // TODO 2: Create an IconButton that adds a new task
            //         - onClick: add Task to tasks list with nextId
            //         - increment nextId
            //         - clear newTaskText
            //         - only enable if newTaskText is not blank
            IconButton(
                onClick = {
                    if (newTaskText.isNotBlank()) {
                        tasks = tasks + Task(nextId, newTaskText.trim())
                        nextId++
                        newTaskText = ""
                    }
                },
                enabled = newTaskText.isNotBlank()
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }

        // Stats Section
        // TODO 3: Display task statistics
        //         Show: "Total: X | Completed: Y | Remaining: Z"
        val completedCount = tasks.count { it.completed }
        val remainingCount = tasks.size - completedCount

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text(
                "Total: ${tasks.size} | Completed: $completedCount | Remaining: $remainingCount",
                modifier = Modifier.padding(12.dp),
                fontSize = 14.sp
            )
        }

        Text("-- Task List --", fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))

        // TODO 4: Implement LazyColumn to display tasks
        //         - Use items() with key parameter for stability
        //         - Each item should be in a Card
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = tasks,
                key = { task -> task.id }
            ) { task ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // TODO 5: Toggle task completion status on click
                            tasks = tasks.map {
                                if (it.id == task.id) {
                                    it.copy(completed = !it.completed)
                                } else it
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // TODO 6: Show task title with strikethrough if completed
                        //         Use TextDecoration.LineThrough for completed tasks
                        Text(
                            text = task.title,
                            textDecoration = if (task.completed) {
                                TextDecoration.LineThrough
                            } else {
                                TextDecoration.None
                            },
                            color = if (task.completed) Color.Gray else Color.Unspecified,
                            modifier = Modifier.weight(1f)
                        )

                        // TODO 7: Add a delete IconButton for each task
                        //         onClick: remove task from list
                        IconButton(
                            onClick = {
                                tasks = tasks.filter { it.id != task.id }
                            }
                        ) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = Color.Red.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        // TODO 8: Add a "Clear Completed" button
        //         Should remove all completed tasks from the list
        //         Only enable if there are completed tasks
        Button(
            onClick = {
                tasks = tasks.filter { !it.completed }
            },
            enabled = tasks.any { it.completed },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Clear Completed Tasks")
        }

        // TODO 9: Add a "Mark All Complete" button
        //         Should mark all tasks as completed
        //         Only enable if there are uncompleted tasks
        Button(
            onClick = {
                tasks = tasks.map { it.copy(completed = true) }
            },
            enabled = tasks.any { !it.completed },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Mark All Complete")
        }

        // TODO 10: Bonus - Add LazyColumn with sections
        //          Create a second list grouped by completion status
        //          Use stickyHeader for section titles

        Text(
            "-- Grouped View --",
            fontSize = 16.sp,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )

        LazyColumn(
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth()
        ) {
            val pendingTasks = tasks.filter { !it.completed }
            val completedTasks = tasks.filter { it.completed }

            if (pendingTasks.isNotEmpty()) {
                stickyHeader {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            "Pending (${pendingTasks.size})",
                            modifier = Modifier.padding(8.dp),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
                items(pendingTasks) { task ->
                    Text(
                        "• ${task.title}",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
            }

            if (completedTasks.isNotEmpty()) {
                stickyHeader {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            "Completed (${completedTasks.size})",
                            modifier = Modifier.padding(8.dp),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
                items(completedTasks) { task ->
                    Text(
                        "✓ ${task.title}",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                        color = Color.Gray,
                        textDecoration = TextDecoration.LineThrough
                    )
                }
            }
        }

        Text("-- LazyColumn Mastery Complete! --", Modifier.padding(top = 16.dp))
    }
}