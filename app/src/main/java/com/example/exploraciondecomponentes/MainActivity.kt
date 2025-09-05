package com.example.exploracioncomponentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.exploraciondecomponentes.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                DemoLazyColumn() // Aquí cambias el componente que quieres ver
            }
        }
    }
}

/* ============================
   CONTENEDORES
   ============================ */

@Composable fun DemoLazyColumn() {
    LazyColumn {
        items(5) { index -> Text("Item #$index", modifier = Modifier.padding(8.dp)) }
    }
}
@Preview @Composable fun PreviewLazyColumn() { DemoLazyColumn() }

@Composable fun DemoLazyRow() {
    LazyRow {
        items(5) { index -> Text("Row $index", modifier = Modifier.padding(8.dp)) }
    }
}
@Preview @Composable fun PreviewLazyRow() { DemoLazyRow() }

@Composable fun DemoGrid() {
    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
        items(6) { index ->
            Box(
                modifier = Modifier.padding(8.dp).size(80.dp).background(Color.Gray),
                contentAlignment = Alignment.Center
            ) { Text("Grid $index") }
        }
    }
}
@Preview @Composable fun PreviewGrid() { DemoGrid() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun DemoScaffold() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Scaffold Demo") }) },
        floatingActionButton = { FloatingActionButton(onClick = {}) { Text("+") } }
    ) { padding ->
        Text("Contenido principal", modifier = Modifier.padding(padding).padding(16.dp))
    }
}
@Preview @Composable fun PreviewScaffold() { DemoScaffold() }

@Composable fun DemoSurface() {
    Surface(color = Color.LightGray, modifier = Modifier.size(150.dp)) {
        Box(contentAlignment = Alignment.Center) {
            Text("Inside Surface")
        }
    }
}
@Preview @Composable fun PreviewSurface() { DemoSurface() }

/* ============================
   CONTROLES
   ============================ */

@Composable fun DemoAlertDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            title = { Text("Título") },
            text = { Text("Este es un AlertDialog") },
            confirmButton = { Button(onClick = { open = false }) { Text("OK") } }
        )
    }
}
@Preview @Composable fun PreviewAlertDialog() { DemoAlertDialog() }

@Composable fun DemoCard() {
    Card(modifier = Modifier.padding(16.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Este es un Card")
            Text("Agrupa información")
        }
    }
}
@Preview @Composable fun PreviewCard() { DemoCard() }

@Composable fun DemoCheckbox() {
    var checked by remember { mutableStateOf(false) }
    Row { Checkbox(checked = checked, onCheckedChange = { checked = it }); Text("$checked") }
}
@Preview @Composable fun PreviewCheckbox() { DemoCheckbox() }

@Composable fun DemoFloatingActionButton() {
    FloatingActionButton(onClick = {}) { Text("+") }
}
@Preview @Composable fun PreviewFAB() { DemoFloatingActionButton() }

@Composable fun DemoIcon() {
    Icon(painter = painterResource(id = R.drawable.ic_launcher_foreground), contentDescription = null)
}
@Preview @Composable fun PreviewIcon() { DemoIcon() }

@Composable fun DemoImage() {
    Image(painter = painterResource(id = R.drawable.ic_launcher_foreground), contentDescription = null, modifier = Modifier.size(100.dp))
}
@Preview @Composable fun PreviewImage() { DemoImage() }

@Composable fun DemoProgressBar() { CircularProgressIndicator() }
@Preview @Composable fun PreviewProgressBar() { DemoProgressBar() }

@Composable fun DemoRadioButton() {
    var selected by remember { mutableStateOf(false) }
    Row { RadioButton(selected = selected, onClick = { selected = !selected }); Text("$selected") }
}
@Preview @Composable fun PreviewRadioButton() { DemoRadioButton() }

@Composable fun DemoSlider() {
    var value by remember { mutableStateOf(0.5f) }
    Slider(value = value, onValueChange = { value = it })
}
@Preview @Composable fun PreviewSlider() { DemoSlider() }

@Composable fun DemoSpacer() {
    Column {
        Text("Arriba"); Spacer(modifier = Modifier.height(20.dp)); Text("Abajo")
    }
}
@Preview @Composable fun PreviewSpacer() { DemoSpacer() }

@Composable fun DemoSwitch() {
    var checked by remember { mutableStateOf(false) }
    Switch(checked = checked, onCheckedChange = { checked = it })
}
@Preview @Composable fun PreviewSwitch() { DemoSwitch() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun DemoTopAppBar() {
    TopAppBar(title = { Text("TopAppBar Demo") })
}
@Preview @Composable fun PreviewTopAppBar() { DemoTopAppBar() }

@Composable fun DemoOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(value = text, onValueChange = { text = it }, label = { Text("Nombre") })
}
@Preview @Composable fun PreviewOutlinedTextField() { DemoOutlinedTextField() }

@Composable fun DemoDivider() {
    Column { Text("Arriba"); Divider(); Text("Abajo") }
}
@Preview @Composable fun PreviewDivider() { DemoDivider() }
