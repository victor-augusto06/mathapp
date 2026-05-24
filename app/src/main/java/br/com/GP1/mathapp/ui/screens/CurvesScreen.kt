package br.com.GP1.mathapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.GP1.mathapp.math.curves.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurvesScreen() {
    val methods = listOf("Regressão Linear", "Mínimos Quadrados (MMQ)")
    var selectedMethod by remember { mutableStateOf(methods[0]) }
    var methodExpanded by remember { mutableStateOf(false) }
    var degreeText by remember { mutableStateOf("2") }
    data class Point(var x: String = "", var y: String = "")

    val points = remember { mutableStateListOf(Point(), Point(), Point()) }

    var calculationResult by remember { mutableStateOf<CurveResult?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        Text("Ajuste de Curvas", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(expanded = methodExpanded, onExpandedChange = { methodExpanded = it }) {
            OutlinedTextField(
                value = selectedMethod, onValueChange = {}, readOnly = true,
                label = { Text("Selecione o Método") }, modifier = Modifier.menuAnchor().fillMaxWidth(),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = methodExpanded) }
            )
            ExposedDropdownMenu(expanded = methodExpanded, onDismissRequest = { methodExpanded = false }) {
                methods.forEach { m ->
                    DropdownMenuItem(text = { Text(m) }, onClick = { selectedMethod = m; methodExpanded = false; calculationResult = null })
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (selectedMethod == "Mínimos Quadrados (MMQ)") {
            OutlinedTextField(
                value = degreeText, onValueChange = { degreeText = it },
                label = { Text("Grau do Polinômio") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Text("Pontos da Tabela:", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        points.forEachIndexed { index, point ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("P${index + 1}", modifier = Modifier.width(30.dp), fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = point.x, onValueChange = { points[index] = point.copy(x = it) },
                    label = { Text("X") }, modifier = Modifier.weight(1f), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = point.y, onValueChange = { points[index] = point.copy(y = it) },
                    label = { Text("Y") }, modifier = Modifier.weight(1f), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                IconButton(onClick = { if (points.size > 2) points.removeAt(index) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Remover Ponto", tint = MaterialTheme.colorScheme.error)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { points.add(Point()) },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
        ) {
            Text("Adicionar Ponto (+)")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            modifier = Modifier.fillMaxWidth().height(50.dp),
            onClick = {
                val arrayX = points.map { it.x.toDoubleOrNull() ?: 0.0 }.toDoubleArray()
                val arrayY = points.map { it.y.toDoubleOrNull() ?: 0.0 }.toDoubleArray()
                val degree = degreeText.toIntOrNull() ?: 2

                calculationResult = when (selectedMethod) {
                    "Regressão Linear" -> LinearRegressionMethod().fit(arrayX, arrayY)
                    "Mínimos Quadrados (MMQ)" -> LeastSquaresMethod(degree).fit(arrayX, arrayY)
                    else -> null
                }
            }
        ) {
            Text("Ajustar Curva", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        calculationResult?.let { result ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = if (result.success) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.errorContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = if (result.success) "Sucesso!" else "Falha", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    if (result.success) {
                        Text("Equação:", fontWeight = FontWeight.Bold)
                        Text(result.equa, fontSize = 20.sp, color = Color.Black)
                    } else {
                        Text("Erro: ${result.errorMessage}", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}