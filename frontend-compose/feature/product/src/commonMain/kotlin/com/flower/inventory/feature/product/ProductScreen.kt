package com.flower.inventory.feature.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.flower.inventory.core.model.ProductCategory
import com.flower.inventory.core.model.ProductResponse
import com.flower.inventory.core.model.RegisterProductRequest
import com.flower.inventory.core.model.displayName
import com.flower.inventory.core.network.NetworkResult
import com.flower.inventory.core.ui.LabeledField
import com.flower.inventory.core.ui.SectionCard
import com.flower.inventory.core.ui.StatusMessage
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductFeatureScreen(repository: ProductRepository, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    var keyword by remember { mutableStateOf("") }
    var barcode by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<ProductCategory?>(null) }
    val products = remember { mutableStateListOf<ProductResponse>() }
    var lookupResult by remember { mutableStateOf<ProductResponse?>(null) }
    var message by remember { mutableStateOf<String?>(null) }

    var name by remember { mutableStateOf("") }
    var registerCategory by remember { mutableStateOf(ProductCategory.PLANT) }
    var purchasePrice by remember { mutableStateOf("0") }
    var salePrice by remember { mutableStateOf("0") }
    var unit by remember { mutableStateOf("EA") }
    var description by remember { mutableStateOf("") }
    var categoryExpanded by remember { mutableStateOf(false) }

    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        StatusMessage(message)

        SectionCard("상품 검색 / 바코드 조회") {
            LabeledField(label = "검색어", value = keyword, onValueChange = { keyword = it })
            LabeledField(label = "바코드 조회", value = barcode, onValueChange = { barcode = it })
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = {
                    scope.launch {
                        when (val result = repository.search(keyword.ifBlank { null }, selectedCategory)) {
                            is NetworkResult.Success -> {
                                products.clear()
                                products.addAll(result.data)
                                message = "상품 ${result.data.size}건을 조회했습니다."
                            }
                            is NetworkResult.Failure -> message = result.message
                        }
                    }
                }) { Text("상품 조회") }
                Button(onClick = {
                    scope.launch {
                        if (barcode.isBlank()) {
                            message = "바코드를 입력하세요."
                            return@launch
                        }
                        when (val result = repository.getByBarcode(barcode)) {
                            is NetworkResult.Success -> {
                                lookupResult = result.data
                                message = "바코드 조회 성공"
                            }
                            is NetworkResult.Failure -> message = result.message
                        }
                    }
                }) { Text("바코드 조회") }
            }
            lookupResult?.let { product ->
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(product.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("코드: ${product.productCode} / 바코드: ${product.barcode}")
                        Text("판매가: ${product.salePrice} / 입고가: ${product.purchasePrice}")
                    }
                }
            }
            if (products.isNotEmpty()) {
                Divider()
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(products, key = { it.id }) { product ->
                        Card {
                            Column(Modifier.padding(12.dp)) {
                                Text(product.name, fontWeight = FontWeight.Bold)
                                Text("${product.category.displayName()} · ${product.salePrice} · ${product.barcode}")
                            }
                        }
                    }
                }
            }
        }

        SectionCard("상품 등록") {
            LabeledField(label = "상품명", value = name, onValueChange = { name = it })
            ExposedDropdownMenuBox(expanded = categoryExpanded, onExpandedChange = { categoryExpanded = !categoryExpanded }) {
                OutlinedTextField(
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    value = registerCategory.displayName(),
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("카테고리") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                )
                ExposedDropdownMenu(expanded = categoryExpanded, onDismissRequest = { categoryExpanded = false }) {
                    ProductCategory.entries.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.displayName()) },
                            onClick = {
                                registerCategory = category
                                categoryExpanded = false
                            },
                        )
                    }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = purchasePrice, onValueChange = { purchasePrice = it }, label = { Text("입고가") })
                OutlinedTextField(value = salePrice, onValueChange = { salePrice = it }, label = { Text("판매가") })
                OutlinedTextField(value = unit, onValueChange = { unit = it }, label = { Text("단위") })
            }
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = description,
                onValueChange = { description = it },
                label = { Text("설명") },
            )
            Button(onClick = {
                scope.launch {
                    val request = RegisterProductRequest(
                        name = name,
                        category = registerCategory,
                        purchasePrice = purchasePrice.toDoubleOrNull() ?: 0.0,
                        salePrice = salePrice.toDoubleOrNull() ?: 0.0,
                        unit = unit,
                        description = description.ifBlank { null },
                    )
                    when (val result = repository.register(request)) {
                        is NetworkResult.Success -> {
                            message = "상품 등록 완료: ${result.data.productCode}"
                            name = ""
                            purchasePrice = "0"
                            salePrice = "0"
                            unit = "EA"
                            description = ""
                        }
                        is NetworkResult.Failure -> message = result.message
                    }
                }
            }) {
                Text("상품 등록")
            }
        }
    }
}
