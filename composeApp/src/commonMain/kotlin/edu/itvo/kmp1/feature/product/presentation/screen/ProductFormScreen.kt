package edu.itvo.kmp1.feature.product.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.feature.product.domain.model.Product
import edu.itvo.kmp1.feature.product.presentation.component.ProductFormCard
import edu.itvo.kmp1.feature.product.presentation.event.ProductEvent
import edu.itvo.kmp1.feature.product.presentation.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductFormScreen(
    viewModel: ProductViewModel,
    onBack: () -> Unit
) {
    var id by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }
    var applyTax by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Product Form") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            ProductFormCard(
                id = id,
                name = name,
                price = price,
                description = description,
                category = category,
                stock = stock,
                applyTax = applyTax,
                onIdChange = { id = it },
                onNameChange = { name = it },
                onPriceChange = { price = it },
                onDescriptionChange = { description = it },
                onCategoryChange = { category = it },
                onStockChange = { stock = it },
                onApplyTaxChange = { applyTax = it },
                onSaveClick = {
                    viewModel.onEvent(
                        ProductEvent.SaveProduct(
                            Product(
                                id = id,
                                name = name,
                                price = price.toDoubleOrNull() ?: 0.0,
                                description = description,
                                category = category,
                                stock = stock.toIntOrNull() ?: 0,
                                applyTax = applyTax
                            )
                        )
                    )
                    id = ""
                    name = ""
                    price = ""
                    description = ""
                    category = ""
                    stock = ""
                    applyTax = false
                    onBack()
                }
            )
        }
    }
}
