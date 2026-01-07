package org.alex.dev.feature.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */


@Composable
fun DetailScreen(id: String, onBack: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        Text("Detalle: $id")
        Button(onClick = onBack) { Text("Volver") }
    }
}