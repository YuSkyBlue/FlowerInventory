package com.flower.inventory.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.flower.inventory.core.network.FlowerApiClient
import com.flower.inventory.core.network.PlatformBaseUrl
import com.flower.inventory.core.ui.FlowerTheme
import com.flower.inventory.core.ui.SectionCard
import com.flower.inventory.feature.inventory.InventoryFeatureScreen
import com.flower.inventory.feature.inventory.InventoryRepository
import com.flower.inventory.feature.label.LabelFeatureScreen
import com.flower.inventory.feature.label.LabelRepository
import com.flower.inventory.feature.product.ProductFeatureScreen
import com.flower.inventory.feature.product.ProductRepository
import com.flower.inventory.feature.sale.SaleFeatureScreen
import com.flower.inventory.feature.sale.SaleRepository

@Composable
fun FlowerInventoryApp() {
    FlowerTheme {
        var activeScreen by remember { mutableStateOf(AppScreen.Dashboard) }
        var baseUrlInput by remember { mutableStateOf(PlatformBaseUrl.defaultBaseUrl) }
        val api = remember(baseUrlInput) { FlowerApiClient(baseUrlInput) }
        val productRepository = remember(api) { ProductRepository(api) }
        val inventoryRepository = remember(api) { InventoryRepository(api) }
        val saleRepository = remember(api) { SaleRepository(api) }
        val labelRepository = remember(api) { LabelRepository(api) }

        Scaffold(
            bottomBar = {
                NavigationBar {
                    AppScreen.entries.forEach { screen ->
                        NavigationBarItem(
                            selected = activeScreen == screen,
                            onClick = { activeScreen = screen },
                            icon = {},
                            label = { Text(screen.title) },
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                SectionCard("Backend 연결 설정") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = baseUrlInput,
                            onValueChange = { baseUrlInput = it },
                            label = { Text("Base URL") },
                            singleLine = true,
                        )
                    }
                    Text(
                        text = "Android 기본값은 10.0.2.2, Desktop 기본값은 localhost 입니다.",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }

                when (activeScreen) {
                    AppScreen.Dashboard -> DashboardScreen(baseUrlInput)
                    AppScreen.Product -> ProductFeatureScreen(productRepository)
                    AppScreen.Inventory -> InventoryFeatureScreen(inventoryRepository)
                    AppScreen.Sale -> SaleFeatureScreen(saleRepository)
                    AppScreen.Label -> LabelFeatureScreen(labelRepository)
                }
            }
        }
    }
}

@Composable
private fun DashboardScreen(baseUrl: String) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionCard("Flower Inventory Frontend") {
            Text("모든 프론트를 Compose 기반으로 통일하기 위한 1차 멀티모듈 샘플입니다.")
            Text("- Android: 현장 스캔 / 판매 / 입출고")
            Text("- Desktop: Windows Admin / 상품 관리 / 라벨")
            Text("- Backend: Spring Boot Hexagonal API")
        }

        SectionCard("현재 연결 서버") {
            Text(baseUrl, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }

        SectionCard("권장 구현 흐름") {
            Text("1. Product 화면에서 상품 등록 / 검색")
            Text("2. Inventory 화면에서 입고 / 재고조정 / 출고")
            Text("3. Sale 화면에서 판매 생성 / 상세 조회")
            Text("4. Label 화면에서 라벨 데이터 조회 / 출력 이력 저장")
        }
    }
}
