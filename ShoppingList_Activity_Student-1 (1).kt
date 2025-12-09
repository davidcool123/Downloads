// --------------------------------------------------------------
// Student Activity – Shopping List App with States & LazyColumn
// Topic: State management, LazyColumn, user interactions, filtering
// Instructions: Follow each TODO. Run the app often to test.
// Target: Create a functional shopping list with categories.
// --------------------------------------------------------------

// ✅ Example of the final goal:
// A shopping list app where users can:
// - Add items with name, quantity, and category
// - View items grouped by category with sticky headers
// - Mark items as purchased (strikethrough)
// - Filter by status (all/purchased/not purchased)
// - Delete items with swipe or button
// - See statistics (total items, categories, purchased %)

package com.example.statesandlistsapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// 1) Data Model
// TODO 1: Create a data class called ShoppingItem with:
//         - id: Int
//         - name: String
//         - quantity: Int
//         - category: String
//         - purchased: Boolean (default false)
// Example:
// data class ShoppingItem(
//     val id: Int,
//     val name: String,
//     ...
// )


// 2) Main Composable
// TODO 2: Create the main @Composable function ShoppingListScreen()
//         Initialize empty state for the shopping list
//         (Hint: use remember { mutableStateOf(listOf<ShoppingItem>()) })
@Composable
fun ShoppingListScreen() {
    // TODO 3: Create state variables:
    //         - items: List<ShoppingItem>
    //         - inputName: String for item name input
    //         - inputQuantity: String for quantity input
    //         - selectedCategory: String for category selection
    //         - nextId: Int to track unique IDs
    //         - filterMode: String to track current filter ("all", "purchased", "not_purchased")
    
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Shopping List", style = MaterialTheme.typography.headlineMedium)
        
        // 3) Input Section
        // TODO 4: Create input fields in a Card:
        //         - OutlinedTextField for item name
        //         - OutlinedTextField for quantity (numbers only)
        //         - Row of category selection chips or dropdown
        //         Categories: "Produce", "Dairy", "Meat", "Bakery", "Other"
        // Example structure:
        // Card {
        //     Column(padding) {
        //         OutlinedTextField(...)
        //         OutlinedTextField(...)
        //         CategorySelector(...)
        //         Button(onClick = { /* add item */ })
        //     }
        // }
        
        
        // 4) Filter Chips
        // TODO 5: Create a Row with FilterChip components:
        //         - "All" chip (show all items)
        //         - "To Buy" chip (show not purchased)
        //         - "Purchased" chip (show purchased only)
        //         Update filterMode state when chips are clicked
        // Example:
        // Row {
        //     FilterChip(
        //         selected = filterMode == "all",
        //         onClick = { filterMode = "all" },
        //         label = { Text("All") }
        //     )
        //     ...
        // }
        
        
        // 5) Statistics Card
        // TODO 6: Display shopping statistics in a Card:
        //         - Total items count
        //         - Items purchased vs remaining
        //         - Number of categories
        //         - Purchased percentage with LinearProgressIndicator
        // Example:
        // Card {
        //     Text("Total: ${items.size} items")
        //     LinearProgressIndicator(progress = purchasedPercentage)
        // }
        
        
        // 6) Shopping List Display
        // TODO 7: Implement LazyColumn with:
        //         - Group items by category
        //         - Use stickyHeader for each category
        //         - Apply current filter
        //         - Sort categories alphabetically
        // Structure:
        // LazyColumn {
        //     categories.forEach { category ->
        //         stickyHeader {
        //             Text(category)
        //         }
        //         items(categoryItems) { item ->
        //             ShoppingItemCard(item)
        //         }
        //     }
        // }
        
        
        // 7) Item Card Component
        // TODO 8: Create a @Composable for each shopping item:
        //         - Show name, quantity, category
        //         - Checkbox or click to mark as purchased
        //         - Strikethrough text when purchased
        //         - Delete button or swipe to delete
        //         - Different colors for different categories
        // Example:
        // @Composable
        // fun ShoppingItemCard(
        //     item: ShoppingItem,
        //     onTogglePurchased: () -> Unit,
        //     onDelete: () -> Unit
        // ) {
        //     Card {
        //         Row {
        //             Checkbox(...)
        //             Column {
        //                 Text(item.name, textDecoration = ...)
        //                 Text("Qty: ${item.quantity}")
        //             }
        //             IconButton(onClick = onDelete) {
        //                 Icon(Icons.Default.Delete, ...)
        //             }
        //         }
        //     }
        // }
        
    }
    
    // 8) Clear/Reset Functionality  
    // TODO 9: Add floating action button or menu for:
    //         - Clear all purchased items
    //         - Reset entire list
    //         - Sort by name/category/quantity
}

// 9) Category Helper
// TODO 10: Create a helper @Composable for category selection
//          Could be chips, dropdown, or radio buttons
//          Should update the selectedCategory state
// @Composable
// fun CategorySelector(
//     selected: String,
//     onSelectionChange: (String) -> Unit
// ) {
//     // Implementation here
// }


// 10) Stretch Goal A – Animations
// TODO 11: Add enter/exit animations for list items
//          Use AnimatedVisibility for smooth transitions
//          (Hint: look up animateItemPlacement modifier)


// 11) Stretch Goal B – Persistence
// TODO 12: Replace remember with rememberSaveable
//          This will preserve state across configuration changes
//          Convert data class to Parcelable if needed


// 12) Stretch Goal C – Advanced Features
// TODO 13: Add these advanced features:
//          - Search bar to filter items by name
//          - Quantity increment/decrement buttons in item cards
//          - "Favorite" items that appear at the top
//          - Export list as text to share
//          - Undo snackbar after deletion
