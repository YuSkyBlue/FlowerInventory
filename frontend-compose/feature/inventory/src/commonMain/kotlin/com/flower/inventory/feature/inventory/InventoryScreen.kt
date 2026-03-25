package com.flower.inventory.feature.inventory

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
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
import com.flower.inventory.core.model.AdjustStockRequest
import com.flower.inventory.core.model.InventoryResponse
import com.flower.inventory.core.model.InventoryTransactionResponse
import com.flower.inventory.core.model.InventoryTransactionType
import com.flower.inventory.core.model.ReceiveStockRequest
import com.flower.inventory.core.model.ReleaseStockRequest
import com.flower.inventory.core.model.displayName
import com.flower.inventory.core.network.NetworkResult
import com.flower.inventory.core.ui.LabeledField
import com.flower.inventory.core.ui.SectionCard
import com.flower.inventory.core.ui.StatusMessage
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventoryFeatureScreen(repository: InventoryRepository, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    var productIdText by remember { mutableStateOf("") }
    var qtyText by remember { mutableStateOf("1") }
    var reasonText by remember { mutableStateOf("") }
    var createdByText by remember { mutableStateOf("admin") }
    var inventory by remember { mutableStateOf<InventoryResponse?>(null) }
    val transactions = remember { mutableStateListOf<InventoryTransactionResponse>() }
    var message by remember { mutableStateOf<String?>(null) }
    var expanded by remember { mutableStateOf(false) }
    var transactionType by remember { mutableStateOf(InventoryTransactionType.OUTBOUND) }

    fun productId(): Long? = productIdText.toLongOrNull()
    fun qty(): Int = qtyText.toIntOrNull() ?: 0

    suspend fun refresh(productId: Long) {
        when (val inv = repository.getInventory(productId)) {
            is NetworkResult.Success -> inventory = inv.data
            is NetworkResult.Failure -> message = inv.message
        }
        when (val tx = repository.getTransactions(productId)) {
            is NetworkResult.Success -> {
                transactions.clear()
                transactions.addAll(tx.data)
            }
            is NetworkResult.Failure -> message = tx.message
        }
    }

    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        StatusMessage(message)
        SectionCard("재고 조회 / 입고 / 출고 / 조정") {
            LabeledField("상품 ID", productIdText, { productIdText = it })
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = qtyText, onValueChange = { qtyText = it }, label = { Text("수량") })
                OutlinedTextField(value = reasonText, onValueChange = { reasonText = it }, label = { Text("사유") })
                OutlinedTextField(value = createdByText, onValueChange = { createdByText = it }, label = { Text("처리자") })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    scope.launch {
                        val id = productId()
                        if (id == null) {
                            message = "상품 ID를 입력하세요."
                            return@launch
                        }
                        refresh(id)
                        message = "재고 조회 완료"
                    }
                }) { Text("재고 조회") }
                Button(onClick = {
                    scope.launch {
                        val id = productId()
                        if (id == null) {
                            message = "상품 ID를 입력하세요."
                            return@launch
                        }
                        when (val result = repository.inbound(ReceiveStockRequest(id, qty(), reasonText.ifBlank { null }, createdByText.ifBlank { null }))) {
                            is NetworkResult.Success -> {
                                inventory = result.data
                                refresh(id)
                                message = "입고 처리 완료"
                            }
                            is NetworkResult.Failure -> message = result.message
                        }
                    }
                }) { Text("입고") }
                Button(onClick = {
                    scope.launch {
                        val id = productId()
                        if (id == null) {
                            message = "상품 ID를 입력하세요."
                            return@launch
                        }
                        when (val result = repository.adjust(AdjustStockRequest(id, qty(), reasonText.ifBlank { null }, createdByText.ifBlank { null }))) {
                            is NetworkResult.Success -> {
                                inventory = result.data
                                refresh(id)
                                message = "재고 조정 완료"
                            }
                            is NetworkResult.Failure -> message = result.message
                        }
                    }
                }) { Text("재고 조정") }
            }
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    value = transactionType.displayName(),
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("출고 유형") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    listOf(
                        InventoryTransactionType.OUTBOUND,
                        InventoryTransactionType.DISPOSAL,
                        InventoryTransactionType.SALE,
                    ).forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type.displayName()) },
                            onClick = {
                                transactionType = type
                                expanded = false
                            },
                        )
                    }
                }
            }
            Button(onClick = {
                scope.launch {
                    val id = productId()
                    if (id == null) {
                        message = "상품 ID를 입력하세요."
                        return@launch
                    }
                    when (
                        val result = repository.outbound(
                            ReleaseStockRequest(id, qty(), transactionType, reasonText.ifBlank { null }, createdByText.ifBlank { null })
                        )
                    ) {
                        is NetworkResult.Success -> {
                            inventory = result.data
                            refresh(id)
                            message = "출고 처리 완료"
                        }
                        is NetworkResult.Failure -> message = result.message
                    }
                }
            }) { Text("출고 / 폐기") }

            inventory?.let {
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(it.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("현재 재고: ${it.currentQty}")
                        Text("상품 코드: ${it.productCode}")
                    }
                }
            }
        }

        SectionCard("재고 이력") {
            if (transactions.isEmpty()) {
                Text("표시할 재고 이력이 없습니다.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(transactions, key = { it.id }) { tx ->
                        Card {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(tx.transactionType.displayName(), fontWeight = FontWeight.Bold)
                                Text("${tx.beforeQty} -> ${tx.afterQty} (수량 ${tx.qty})")
                                Text("사유: ${tx.reason ?: "-"}")
                            }
                        }
                    }
                }
            }
        }
    }
}
