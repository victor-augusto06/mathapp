package br.com.GP1.mathapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.GP1.mathapp.math.systems.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SystemsScreen() {
    val methods = listOf("Eliminação de Gauss", "Fatoração LU", "Jacobi", "Gauss-Seidel")
    var selectedMethod by remember { mutableStateOf(methods[0]) }
    var methodExpanded by remember { mutableStateOf(false) }

    var sizeText by remember { mutableStateOf("3") }
    val n = sizeText.toIntOrNull()?.coerceIn(2, 4) ?: 3

    val matrixA = remember { mutableStateMapOf<String, String>() }
    val vectorB = remember { mutableStateMapOf<Int, String>() }
    val guessX = remember { mutableStateMapOf<Int, String>() }

    var tolerance by remember { mutableStateOf("0.001") }
    var maxIterations by remember { mutableStateOf("50") }

    var calculationResult by remember { mutableStateOf<LinearResult?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        Text("Sistemas Lineares", fontSize = 24.sp, fontWeight = FontWeight.Bold)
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

        OutlinedTextField(
            value = sizeText,
            onValueChange = { newValue ->
                if (newValue.isEmpty() || (newValue.toIntOrNull() != null && newValue.toInt() in 2..4)) {
                    sizeText = newValue
                    calculationResult = null
                }
            },
            label = { Text("Tamanho do Sistema (N) - Limite: 2 a 4") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Matriz A e Vetor B:", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        for (i in 0 until n) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(modifier = Modifier.weight(0.7f), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    for (j in 0 until n) {
                        val key = "$i,$j"
                        OutlinedTextField(
                            value = matrixA[key] ?: "", onValueChange = { matrixA[key] = it },
                            modifier = Modifier.weight(1f), singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            label = { Text("A${i+1}${j+1}", fontSize = 10.sp) }
                        )
                    }
                }
                Text(" = ", modifier = Modifier.padding(horizontal = 4.dp))
                OutlinedTextField(
                    value = vectorB[i] ?: "", onValueChange = { vectorB[i] = it },
                    modifier = Modifier.weight(0.2f), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    label = { Text("B${i+1}", fontSize = 10.sp) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedMethod == "Jacobi" || selectedMethod == "Gauss-Seidel") {
            Text("Chute Inicial (X0):", fontWeight = FontWeight.Bold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                for (i in 0 until n) {
                    OutlinedTextField(
                        value = guessX[i] ?: "", onValueChange = { guessX[i] = it },
                        modifier = Modifier.weight(1f), singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        label = { Text("X${i+1}", fontSize = 10.sp) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = tolerance, onValueChange = { tolerance = it },
                    label = { Text("Tolerância") }, modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = maxIterations, onValueChange = { maxIterations = it },
                    label = { Text("Máx. Iterações") }, modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(
            modifier = Modifier.fillMaxWidth().height(50.dp),
            onClick = {
                val matA = Array(n) { i -> DoubleArray(n) { j -> matrixA["$i,$j"]?.toDoubleOrNull() ?: 0.0 } }
                val vetB = DoubleArray(n) { i -> vectorB[i]?.toDoubleOrNull() ?: 0.0 }
                val guessArray = DoubleArray(n) { i -> guessX[i]?.toDoubleOrNull() ?: 0.0 }

                val tol = tolerance.toDoubleOrNull() ?: 0.001
                val maxIter = maxIterations.toIntOrNull() ?: 50

                calculationResult = when (selectedMethod) {
                    "Eliminação de Gauss" -> GaussPivotEliminationMethod().solve(matA, vetB)
                    "Fatoração LU" -> LUFactorizationMethod().solve(matA, vetB)
                    "Jacobi" -> JacobiMethod(maxIter, tol, guessArray).solve(matA, vetB)
                    "Gauss-Seidel" -> GaussSeidelMethod(maxIter, tol, guessArray).solve(matA, vetB)
                    else -> null
                }
            }
        ) {
            Text("Resolver Sistema", fontSize = 18.sp)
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
                        Text("Vetor Solução (X):")
                        result.vet.forEachIndexed { index, value ->
                            Text("X${index + 1} = ${String.format("%.5f", value)}")
                        }
                        if (selectedMethod == "Jacobi" || selectedMethod == "Gauss-Seidel") {
                            Text("Iterações: ${result.iterationsTaken}")
                        }
                    } else {
                        Text("Erro: ${result.errorMessage}", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}