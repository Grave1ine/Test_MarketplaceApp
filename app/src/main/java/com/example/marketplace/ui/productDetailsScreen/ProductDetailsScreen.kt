package com.example.marketplace.ui.productDetailsScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.core_network.ProductDto

@Composable
fun ProductDetailsScreen(
    product: ProductDto,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            product.model,
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            "Категория: ${product.categories.joinToString()}",
            modifier = Modifier.padding(top = 8.dp)
        )

        Text(
            "Цена: ${product.price} ₽",
            modifier = Modifier.padding(top = 8.dp)
        )

        Text(
            "Описание:",
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.titleMedium
        )

        Text(product.description)

        Button(
            onClick = onBack,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Назад")
        }
    }
}