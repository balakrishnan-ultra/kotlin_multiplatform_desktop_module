import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyShortcut
import androidx.compose.ui.window.MenuBar
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "KMP MenuBar Demo") {

        // The MenuBar must be inside a Window scope
        MenuBar {
            // Standard Menu
            Menu("File", mnemonic = 'F') {
                Item(
                    "New Project",
                    shortcut = KeyShortcut(Key.N, ctrl = true),
                    onClick = { println("New Project clicked") }
                )
                Item(
                    "Open...",
                    shortcut = KeyShortcut(Key.O, ctrl = true),
                    onClick = { /* Handle open */ }
                )
                Separator()
                Item("Exit", onClick = { exitApplication() })
            }

            // Menu with Submenus
            Menu("Edit", mnemonic = 'E') {
                Item("Undo", shortcut = KeyShortcut(Key.Z, ctrl = true), onClick = {})
                Item("Redo", shortcut = KeyShortcut(Key.Y, ctrl = true), onClick = {})
                Separator()
                Menu("Advanced") {
                    Item("Clean Cache", onClick = { })
                    Item("Optimize Imports", onClick = { })
                }
            }

            // Menu with State (Checkboxes/RadioButtons)
            Menu("View") {
                CheckboxItem(
                    "Show Side Bar",
                    checked = true,
                    onCheckedChange = { isChecked ->
                        println("Side bar is now: $isChecked")
                    }
                )
            }
        }

        // Your app content goes here
    }
}
//this code working fine no issue
/*package org.example.project
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.*

fun main() = application {
    // 1. MenuBar (Top-level Window Scope)
    /*Window(onCloseRequest = ::exitApplication, title = "KMP Desktop Demo") {
        MenuBar {
            Menu("File", mnemonic = 'F') {
                Item("New", onClick = { println("New clicked") })
                Item("Exit", onClick = { exitApplication() })
            }
            Menu("Help", mnemonic = 'H') {
                Item("About", onClick = { /* Show dialog */ })
            }
        }
        //App()
    }*/

    App()
}

@Composable
@Preview
fun App() {

    // State management
    var textValue by remember { mutableStateOf("") }
    var isChecked by remember { mutableStateOf(false) }
    val radioOptions = listOf("Option A", "Option B", "Option C")
    val (selectedOption, onOptionSelected) = remember { mutableStateOf(radioOptions[0]) }

    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            // 2. TextView (Text)
            Text("User Profile Settings", style = MaterialTheme.typography.h5)

            // 3. TextField (Input)
            TextField(
                value = textValue,
                onValueChange = { textValue = it },
                label = { Text("Enter your name") },
                modifier = Modifier.fillMaxWidth()
            )

            // 4. Checkbox
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { isChecked = it }
                )
                Text("Enable Notifications")
            }

            // 5. RadioButtons
            Text("Select Theme:")
            Column {
                radioOptions.forEach { text ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (text == selectedOption),
                            onClick = { onOptionSelected(text) }
                        )
                        Text(text = text, modifier = Modifier.padding(start = 8.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 6. Button
            Button(
                onClick = { println("Saved: $textValue") },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Save Changes")
            }
        }
    }
}*/
