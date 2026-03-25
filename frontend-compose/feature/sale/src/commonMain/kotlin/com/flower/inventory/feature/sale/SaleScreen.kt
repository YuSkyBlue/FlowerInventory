package com.flower.inventory.feature.sale

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.flower.inventory.core.model.CreateSaleItemRequest
import com.flower.inventory.core.model.CreateSaleRequest
import com.flower.inventory.core.model.PaymentMethod
import com.flower.inventory.core.model.SaleDetailResponse
import com.flower.inventory.core.model.displayName
import com.flower.inventory.core.network.NetworkResult
import com.flower.inventory.core.ui.SectionCard
import com.flower.inventory.core.ui.StatusMessage
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaleFeatureScreen(repository: SaleRepository, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    var message by remember { mutableStateOf<String?>(null) }
    var barcode by remember { mutableStateOf("") }
    var qtyText by remember { mutableStateOf("1") }
    var discountText by remember { mutableStateOf("0") }
    var createdByText by remember { mutableStateOf("staff") }
    var lookupSaleIdText by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var paymentMethod by remember { mutableStateOf(PaymentMethod.CASH) }
    val draftItems = remember { mutableStateListOf<CreateSaleItemRequest>() }
    var lastSaleResult by remember { mutableStateOf<String?>(null) }
    var detail by remember { mutableStateOf<SaleDetailResponse?>(null) }

    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        StatusMessage(message)

        SectionCard("판매 생성") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = barcode, onValueChange = { barcode = it }, label = { Text("바코드") })
                OutlinedTextField(value = qtyText, onValueChange = { qtyText = it }, label = { Text("수량") })
                Button(onClick = {
                    val qty = qtyText.toIntOrNull() ?: 1
                    if (barcode.isBlank()) {
                        message = "바코드를 입력하세요."
                    } else {
                        draftItems.add(CreateSaleItemRequest(barcode, qty))
                        barcode = ""
                        qtyText = "1"
                        message = "판매 항목 추가"
                    }
                }) {
                    Text("항목 추가")
                }
            }
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    value = paymentMethod.displayName(),
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("결제수단") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    PaymentMethod.entries.forEach { method ->
                        DropdownMenuItem(
                            text = { Text(method.displayName()) },
                            onClick = {
                                paymentMethod = method
                                expanded = false
                            },
                        )
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = discountText, onValueChange = { discountText = it }, label = { Text("할인 금액") })
                OutlinedTextField(value = createdByText, onValueChange = { createdByText = it }, label = { Text("판매자") })
            }
            if (draftItems.isNotEmpty()) {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    itemsIndexed(draftItems) { index, item ->
                        Card {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Column {
                                    Text(item.barcode, fontWeight = FontWeight.Bold)
                                    Text("수량 ${item.qty}")
                                }
                                Text("#${index + 1}")
                            }
                        }
                    }
                }
            }
            Button(onClick = {
                scope.launch {
                    if (draftItems.isEmpty()) {
                        message = "판매 항목을 먼저 추가하세요."
                        return@launch
                    }
                    when (
                        val result = repository.create(
                            CreateSaleRequest(
                                items = draftItems.toList(),
                                discountAmount = discountText.toDoubleOrNull() ?: 0.0,
                                paymentMethod = paymentMethod,
                                createdBy = createdByText.ifBlank { null },
                            )
                        )
                    ) {
                        is NetworkResult.Success -> {
                            lastSaleResult = "판매번호 ${result.data.saleNo} / 최종금액 ${result.data.finalAmount}"
                            lookupSaleIdText = result.data.saleId.toString()
                            draftItems.clear()
                            detail = null
                            message = "판매 생성 완료"
                        }
                        is NetworkResult.Failure -> message = result.message
                    }
                }
            }) {
                Text("판매 생성")
            }
            if (!lastSaleResult.isNullOrBlank()) {
                Text(lastSaleResult!!, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            }
        }

        SectionCard("판매 상세 조회") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = lookupSaleIdText, onValueChange = { lookupSaleIdText = it }, label = { Text("판매 ID") })
                Button(onClick = {
                    scope.launch {
                        val saleId = lookupSaleIdText.toLongOrNull()
                        if (saleId == null) {
                            message = "판매 ID를 입력하세요."
                            return@launch
                        }
                        when (val result = repository.getDetail(saleId)) {
                            is NetworkResult.Success -> {
                                detail = result.data
                                message = "판매 상세 조회 완료"
                            }
                            is NetworkResult.Failure -> message = result.message
                        }
                    }
                }) { Text("조회") }
            }
            detail?.let { sale ->
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("${sale.saleNo} (${sale.paymentMethod.displayName()})", fontWeight = FontWeight.Bold)
                        Text("총액 ${sale.subtotalAmount} / 할인 ${sale.discountAmount} / 최종 ${sale.finalAmount}")
                        sale.items.forEach { item ->
                            Text("- ${item.productName} (${item.barcode}) x ${item.qty} = ${item.lineAmount}")
                        }
                    }
                }
            }
        }
    }
}
