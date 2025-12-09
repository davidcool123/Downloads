// --------------------------------------------------------------
// CODE ALONG #1 – State Management Basics in Jetpack Compose
// --------------------------------------------------------------
// Goal: Understand remember, mutableStateOf, and state hoisting
// Run this file in your MainActivity and follow the TODOs.

package com.example.statesandlistsapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StateBasicsCodeAlong() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "== Code Along #1: State Management Basics ==",
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Example 1: Simple counter with state
        var count by remember { mutableStateOf(0) }

        Text(
            text = "Count: $count",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Button(
            onClick = { count++ },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text("Increment")
        }

        // TODO 1: Add a Button that decrements the count (count--)
        //         Label it "Decrement"
        Button(
            onClick = { count-- },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text("Decrement")
        }

        // TODO 2: Add a Button that resets count to 0
        //         Label it "Reset"
        Button(
            onClick = { count = 0 },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Reset")
        }

        // TODO 3: Show a special message when count reaches 10
        //         Use an if statement to conditionally show Text
        if (count >= 10) {
            Text(
                "🎉 You reached 10!",
                color = Color.Green,
                fontSize = 18.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        // TODO 4: Change the count text color based on positive/negative
        //         Positive = Green, Negative = Red, Zero = Default
        val countColor = when {
            count > 0 -> Color.Green
            count < 0 -> Color.Red
            else -> Color.Unspecified
        }

        Text(
            text = "Colored Count: $count",
            color = countColor,
            fontSize = 20.sp,
            modifier = Modifier.padding(top = 16.dp)
        )

        Divider(modifier = Modifier.padding(vertical = 24.dp))

        // Example 2: Text input with state
        var textInput by remember { mutableStateOf("") }

        Text("-- Text Input State --", fontSize = 18.sp)

        // TODO 5: Create a TextField that updates textInput variable
        //         Add a label "Enter text"
        TextField(
            value = textInput,
            onValueChange = { textInput = it },
            label = { Text("Enter text") },
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // TODO 6: Display the text length below the TextField
        //         Show: "Text length: X characters"
        Text(
            "Text length: ${textInput.length} characters",
            modifier = Modifier.padding(top = 8.dp)
        )

        // TODO 7: Add a Clear button that sets textInput to empty string
        Button(
            onClick = { textInput = "" },
            enabled = textInput.isNotEmpty(),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Clear")
        }

        Divider(modifier = Modifier.padding(vertical = 24.dp))

        // Example 3: Checkbox state
        var isChecked by remember { mutableStateOf(false) }

        Text("-- Checkbox State --", fontSize = 18.sp)

        // TODO 8: Create a Row with a Checkbox and Text label
        //         Checkbox should toggle isChecked state
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Checkbox(
                checked = isChecked,
                onCheckedChange = { isChecked = it }
            )
            Text(
                "Enable notifications",
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        // TODO 9: Show different text based on checkbox state
        //         Checked: "Notifications ON", Unchecked: "Notifications OFF"
        Text(
            if (isChecked) "Notifications ON ✓" else "Notifications OFF ✗",
            color = if (isChecked) Color.Green else Color.Gray,
            modifier = Modifier.padding(top = 8.dp)
        )

        // TODO 10: Bonus - Create a list of 3 checkboxes with different options
        //          Track each state independently
        var option1 by remember { mutableStateOf(false) }
        var option2 by remember { mutableStateOf(false) }
        var option3 by remember { mutableStateOf(false) }

        Text(
            "-- Multiple Options --",
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 16.dp)
        )

        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = option1, onCheckedChange = { option1 = it })
                Text("Dark Mode", Modifier.padding(start = 8.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = option2, onCheckedChange = { option2 = it })
                Text("Auto-save", Modifier.padding(start = 8.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = option3, onCheckedChange = { option3 = it })
                Text("Show hints", Modifier.padding(start = 8.dp))
            }
        }

        Text("-- State Management Complete! --", Modifier.padding(top = 24.dp))
    }
}