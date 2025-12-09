package com.example.statesandlistsapp

import android.os.Parcelable
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.stickyHeader
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import kotlinx.parcelize.Parcelize

// 1) Data Model
@Parcelize
data class ShoppingItem(
    val id: Int,
    val name: String,
    val quantity: Int,
    val category: String,
    val purchased: Boolean = false,
    val favorite: Boolean = false
) : Parcelable

// Categories
val categories = listOf("Produce", "Dairy", "Meat", "Bakery", "Other")

// Category colors
val categoryColors = mapOf(
    "Produce" to Color(0xFFA5D6A7),
    "Dairy" to Color(0xFF80DEEA),
    "Meat" to Color(0xFFFFAB91),
    "Bakery" to Color(0xFFFFF59D),
    "Other" to Color(0xFFE1BEE7)
)

// 2) Main Composable
@Composable
fun ShoppingListScreen() {
    // State variables
    var items by rememberSaveable { mutableStateOf(listOf<ShoppingItem>()) }
    var inputName by rememberSaveable { mutableStateOf("") }
    var inputQuantity by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf(categories[0]) }
    var nextId by rememberSaveable { mutableStateOf(0) }
    var filterMode by rememberSaveable { mutableStateOf("all") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var sortMode by rememberSaveable { mutableStateOf("category") }
    var undoItem by remember { mutableStateOf<ShoppingItem?>(null) }
    var showUndo by remember { mutableStateOf(false) }

    val filteredItems = items
        .filter {
            (filterMode == "all" ||
                    (filterMode == "purchased" && it.purchased) ||
                    (filterMode == "not_purchased" && !it.purchased))
                    && it.name.contains(searchQuery, ignoreCase = true)
        }
        .let {
            // Sort favorites first if exist
            val favs = it.filter { i -> i.favorite }
            val nonFavs = it.filterNot { i -> i.favorite }
            val sorted = when (sortMode) {
                "name" -> nonFavs.sortedBy { i -> i.name }
                "category" -> nonFavs.sortedBy { i -> i.category }
                "quantity" -> nonFavs.sortedByDescending { i -> i.quantity }
                else -> nonFavs
            }
            favs + sorted
        }

    val grouped = filteredItems.groupBy { it.category }.toSortedMap()

    val total = items.size
    val purchasedCount = items.count { it.purchased }
    val categoryCount = items.map { it.category }.distinct().size
    val purchasedPercent = if (total == 0) 0f else purchasedCount / total.toFloat()

    Scaffold(
        floatingActionButton = {
            Column {
                FloatingActionButton(
                    onClick = {
                        items = items.filterNot { it.purchased }
                    },
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Text("Clear Purchased")
                }
                FloatingActionButton(
                    onClick = {
                        items = listOf()
                        nextId = 0
                    }
                ) {
                    Text("Reset")
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Shopping List", style = MaterialTheme.typography.headlineMedium)

            // Search Bar for Stretch Goal C
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search items") },
                modifier = Modifier.fillMaxWidth()
            )

            // 3) Input Section
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = inputName,
                        onValueChange = { inputName = it },
                        label = { Text("Item name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = inputQuantity,
                        onValueChange = { if (it.all { c -> c.isDigit() }) inputQuantity = it },
                        label = { Text("Quantity") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    CategorySelector(selected = selectedCategory) {
                        selectedCategory = it
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            if (inputName.isNotBlank() && inputQuantity.isNotBlank()) {
                                items = items + ShoppingItem(
                                    id = nextId++,
                                    name = inputName.trim(),
                                    quantity = inputQuantity.toIntOrNull() ?: 1,
                                    category = selectedCategory
                                )
                                inputName = ""
                                inputQuantity = ""
                            }
                        },
                        enabled = inputName.isNotBlank() && inputQuantity.isNotBlank()
                    ) {
                        Text("Add Item")
                    }
                }
            }

            // 4) Filter Chips
            Row(modifier = Modifier.padding(vertical = 8.dp)) {
                FilterChip(
                    selected = filterMode == "all",
                    onClick = { filterMode = "all" },
                    label = { Text("All") },
                    modifier = Modifier.padding(end = 8.dp)
                )
                FilterChip(
                    selected = filterMode == "not_purchased",
                    onClick = { filterMode = "not_purchased" },
                    label = { Text("To Buy") },
                    modifier = Modifier.padding(end = 8.dp)
                )
                FilterChip(
                    selected = filterMode == "purchased",
                    onClick = { filterMode = "purchased" },
                    label = { Text("Purchased") }
                )
            }

            // Sort Mode Selector (Stretch)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Sort:", Modifier.padding(end = 4.dp))
                SortChip(label = "Category", selected = sortMode == "category") { sortMode = "category" }
                SortChip(label = "Name", selected = sortMode == "name") { sortMode = "name" }
                SortChip(label = "Quantity", selected = sortMode == "quantity") { sortMode = "quantity" }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 5) Statistics Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total: $total items")
                    Text("Purchased: $purchasedCount/${total - purchasedCount}")
                    Text("Categories: $categoryCount")
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(progress = purchasedPercent)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 6) Shopping List Display
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                grouped.forEach { (category, itemsForCat) ->
                    stickyHeader {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = categoryColors[category] ?: Color.LightGray)
                        ) {
                            Text(
                                category,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                    items(
                        items = itemsForCat,
                        key = { it.id }
                    ) { item ->
                        AnimatedVisibility(visible = true) { // TODO: Add removal animation
                            ShoppingItemCard(
                                item = item,
                                onTogglePurchased = {
                                    items = items.map {
                                        if (it.id == item.id)
                                            it.copy(purchased = !it.purchased)
                                        else it
                                    }
                                },
                                onDelete = {
                                    undoItem = item
                                    items = items.filterNot { it.id == item.id }
                                    showUndo = true
                                },
                                onFavoriteToggle = {
                                    items = items.map {
                                        if (it.id == item.id)
                                            it.copy(favorite = !it.favorite)
                                        else it
                                    }
                                },
                                onIncrement = {
                                    items = items.map {
                                        if (it.id == item.id)
                                            it.copy(quantity = it.quantity + 1)
                                        else it
                                    }
                                },
                                onDecrement = {
                                    items = items.map {
                                        if (it.id == item.id && it.quantity > 1)
                                            it.copy(quantity = it.quantity - 1)
                                        else it
                                    }
                                }
                            )
                        }
                    }
                }
            }

            // Undo Snackbar
            if (showUndo && undoItem != null) {
                Snackbar(
                    action = {
                        Button(
                            onClick = {
                                items = items + undoItem!!
                                undoItem = null
                                showUndo = false
                            }
                        ) { Text("Undo") }
                    },
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text("Item deleted")
                }
            }
        }
    }
}

// 9) Category Helper
@Composable
fun CategorySelector(
    selected: String,
    onSelectionChange: (String) -> Unit
) {
    Row {
        categories.forEach { cat ->
            AssistChip(
                onClick = { onSelectionChange(cat) },
                label = { Text(cat) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = if (selected == cat) categoryColors[cat] ?: Color.Gray else Color.Transparent
                ),
                modifier = Modifier.padding(end = 8.dp)
            )
        }
    }
}

// 7) Item Card Component
@Composable
fun ShoppingItemCard(
    item: ShoppingItem,
    onTogglePurchased: () -> Unit,
    onDelete: () -> Unit,
    onFavoriteToggle: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
            .animateContentSize(),
        colors = CardDefaults.cardColors(
            containerColor = categoryColors[item.category] ?: Color.LightGray
        )
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = item.purchased,
                onCheckedChange = { onTogglePurchased() }
            )
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        item.name,
                        textDecoration = if (item.purchased) TextDecoration.LineThrough else null,
                        style = if (item.favorite) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyLarge
                    )
                    IconButton(onClick = onFavoriteToggle) {
                        Icon(
                            imageVector = if (item.favorite) Icons.Default.Delete else Icons.Default.Delete, // Change to Star icons
                            contentDescription = "Favorite"
                        )
                    }
                }
                Text("Qty: ${item.quantity}")
                Row {
                    Button(
                        onClick = onIncrement,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.size(24.dp)
                    ) { Text("+") }
                    Button(
                        onClick = onDecrement,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.size(24.dp)
                    ) { Text("-") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(item.category, style = MaterialTheme.typography.bodySmall)
                }
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}

@Composable
fun SortChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        modifier = Modifier.padding(end = 4.dp)
    )
}