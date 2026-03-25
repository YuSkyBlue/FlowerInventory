package com.flower.inventory.feature.label

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.flower.inventory.core.model.LabelDataResponse
import com.flower.inventory.core.model.RecordLabelPrintRequest
import com.flower.inventory.core.network.NetworkResult
import com.flower.inventory.core.ui.SectionCard
import com.flower.inventory.core.ui.StatusMessage
import kotlinx.coroutines.launch

@Composable
fun LabelFeatureScreen(repository: LabelRepository, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    var productIdText by remember { mutableStateOf("") }
    var printCountText by remember { mutableStateOf("1") }
    var printedByText by remember { mutableStateOf("admin") }
    var message by remember { mutableStateOf<String?>(null) }
    var labelData by remember { mutableStateOf<LabelDataResponse?>(null) }

    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        StatusMessage(message)

        SectionCard("라벨 조회 / 출력 이력 저장") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = productIdText, onValueChange = { productIdText = it }, label = { Text("상품 ID") })
                OutlinedTextField(value = printCountText, onValueChange = { printCountText = it }, label = { Text("출력 수량") })
                OutlinedTextField(value = printedByText, onValueChange = { printedByText = it }, label = { Text("출력자") })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    scope.launch {
                        val productId = productIdText.toLongOrNull()
                        if (productId == null) {
                            message = "상품 ID를 입력하세요."
                            return@launch
                        }
                        when (val result = repository.getLabel(productId, printCountText.toIntOrNull())) {
                            is NetworkResult.Success -> {
                                labelData = result.data
                                message = "라벨 데이터 조회 완료"
                            }
                            is NetworkResult.Failure -> message = result.message
                        }
                    }
                }) { Text("라벨 조회") }
                Button(onClick = {
                    scope.launch {
                        val productId = productIdText.toLongOrNull()
                        if (productId == null) {
                            message = "상품 ID를 입력하세요."
                            return@launch
                        }
                        when (
                            val result = repository.recordPrint(
                                RecordLabelPrintRequest(
                                    productId = productId,
                                    labelType = "PRICE_TAG",
                                    printedCount = printCountText.toIntOrNull() ?: 1,
                                    printedBy = printedByText.ifBlank { null },
                                )
                            )
                        ) {
                            is NetworkResult.Success -> message = "라벨 출력 이력 저장 완료"
                            is NetworkResult.Failure -> message = result.message
                        }
                    }
                }) { Text("출력 이력 저장") }
            }
            labelData?.let { data ->
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(data.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("상품코드: ${data.productCode}")
                        Text("바코드: ${data.barcode}")
                        Text("판매가: ${data.salePrice}")
                        Text("출력 수량: ${data.printCount}")
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(MaterialTheme.shapes.medium)
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .padding(16.dp),
                        ) {
                            Text("[Barcode Preview]", fontWeight = FontWeight.SemiBold)
                            Text(data.barcode, style = MaterialTheme.typography.headlineSmall)
                        }
                    }
                }
            }
        }
    }
}
