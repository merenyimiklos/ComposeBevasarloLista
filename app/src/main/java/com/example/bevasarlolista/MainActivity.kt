package com.example.bevasarlolista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bevasarlolista.ui.theme.BevasarloListaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BevasarloListaTheme {
                MaterialTheme {
                    ShoppingListApp()
                }
            }
        }
    }
}

data class Product(val name: String, val imageRes: Int)

@Composable
fun ShoppingListApp() {
    // Alap lista
    val products = remember {
        mutableStateListOf(
            Product("Alma", R.drawable.alma),
            Product("Banán", R.drawable.banan),
            Product("Kenyér", R.drawable.kenyer)
        )
    }

    var newProductName by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var selectedImage by remember { mutableStateOf(R.drawable.kenyer) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Új termék felvétel
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            //Extra feladat
            /*
            Box {
                Button(onClick = { expanded = true }) {
                    Text("Válassz képet")
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Alma") },
                        onClick = { selectedImage = R.drawable.alma; expanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Banán") },
                        onClick = { selectedImage = R.drawable.banan; expanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Kenyér") },
                        onClick = { selectedImage = R.drawable.kenyer; expanded = false }
                    )
                }
            }
            */

            var chosenImage by remember { mutableStateOf(R.drawable.kenyer) }

            //ImageDropdown(onImageSelected = { chosenImage = it })
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = newProductName,
                onValueChange = { newProductName = it },
                label = { Text("Új termék") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                if (newProductName.isNotBlank()) {
                    products.add(Product(newProductName, R.drawable.kenyer)) // default kép
                    //Extra feladat
                    //products.add(Product(newProductName, selectedImage))
                    //EXTRA EXTRA feladat
                    //products.add(Product(newProductName, chosenImage))
                    newProductName = ""
                }
            }) {
                Text("Hozzáad")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista
        LazyColumn {
            items(products) { product ->
                ProductRow(product = product, onRemove = { products.remove(product) })
            }
        }
    }
}

@Composable
fun ProductRow(product: Product, onRemove: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = product.imageRes),
            contentDescription = product.name,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = product.name,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        Button(onClick = onRemove) {
            Text("Törlés")
        }
    }
}

@Composable
fun ImageDropdown(
    onImageSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedImage by remember { mutableStateOf(R.drawable.kenyer) }
    var selectedName by remember { mutableStateOf("Kenyér") }

    val options = listOf(
        "Alma" to R.drawable.alma,
        "Banán" to R.drawable.banan,
        "Kenyér" to R.drawable.kenyer
    )

    Box {
        // Gomb a kiválasztott képpel és névvel
        Button(onClick = { expanded = true }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = selectedImage),
                    contentDescription = selectedName,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(selectedName)
            }
        }

        // Legördülő menü
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { (name, imageRes) ->
                DropdownMenuItem(
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = imageRes),
                                contentDescription = name,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(name)
                        }
                    },
                    onClick = {
                        selectedImage = imageRes
                        selectedName = name
                        expanded = false
                        onImageSelected(imageRes) // visszaadjuk a választást
                    }
                )
            }
        }
    }
}