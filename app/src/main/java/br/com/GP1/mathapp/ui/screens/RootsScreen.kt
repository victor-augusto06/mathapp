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
import br.com.GP1.mathapp.math.roots.*
import net.objecthunter.exp4j.ExpressionBuilder
import kotlin.math.pow

data class PredefinedFunction(
    val name: String,
    val f: (Double) -> Double,
    val derivative: (Double) -> Double,
    val g: (Double) -> Double
)

val availableFunctions = listOf(
    PredefinedFunction(
        name = "f(x) = x² - 4",
        f = { x -> x * x - 4.0 },
        derivative = { x -> 2 * x },
        g = { x -> 4.0 / x }
    ),
    PredefinedFunction(
        name = "f(x) = x³ - 9x + 3",
        f = { x -> x.pow(3) - 9 * x + 3.0 },
        derivative = { x -> 3 * x.pow(2) - 9.0 },
        g = { x -> (x.pow(3) + 3.0) / 9.0 }
    )
)

val availableMethods = listOf("Bisseção", "Ponto Fixo", "Newton-Raphson", "Secantes")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootsScreen() {
    var isCustomFunction by remember { mutableStateOf(false) }
    var userFunctionText by remember { mutableStateOf("x^2 - 4") }

    var selectedFunction by remember { mutableStateOf(availableFunctions[0]) }
    var selectedMethod by remember { mutableStateOf(availableMethods[0]) }

    var functionExpanded by remember { mutableStateOf(false) }
    var methodExpanded by remember { mutableStateOf(false) }

    var paramA by remember { mutableStateOf("") }
    var paramB by remember { mutableStateOf("") }
    var guess0 by remember { mutableStateOf("") }
    var guess1 by remember { mutableStateOf("") }
    var tolerance by remember { mutableStateOf("0.001") }
    var maxIterations by remember { mutableStateOf("50") }

    var calculationResult by remember { mutableStateOf<RootResult?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Raízes de Funções", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Switch(
                checked = isCustomFunction,
                onCheckedChange = { isCustomFunction = it; calculationResult = null }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Digitar função manualmente")
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (isCustomFunction) {
            OutlinedTextField(
                value = userFunctionText,
                onValueChange = { userFunctionText = it },
                label = { Text("Digite a função f(x)") },
                placeholder = { Text("Ex: x^2 - 5*x + 6") },
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            ExposedDropdownMenuBox(
                expanded = functionExpanded,
                onExpandedChange = { functionExpanded = it }
            ) {
                OutlinedTextField(
                    value = selectedFunction.name,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Selecione a Função") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = functionExpanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = functionExpanded,
                    onDismissRequest = { functionExpanded = false }
                ) {
                    availableFunctions.forEach { func ->
                        DropdownMenuItem(
                            text = { Text(func.name) },
                            onClick = {
                                selectedFunction = func
                                functionExpanded = false
                                calculationResult = null
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded = methodExpanded,
            onExpandedChange = { methodExpanded = it }
        ) {
            OutlinedTextField(
                value = selectedMethod,
                onValueChange = {},
                readOnly = true,
                label = { Text("Selecione o Método") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = methodExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = methodExpanded,
                onDismissRequest = { methodExpanded = false }
            ) {
                availableMethods.forEach { method ->
                    DropdownMenuItem(
                        text = { Text(method) },
                        onClick = {
                            selectedMethod = method
                            methodExpanded = false
                            calculationResult = null
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedMethod == "Bisseção") {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = paramA, onValueChange = { paramA = it },
                    label = { Text("Intervalo A") }, modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = paramB, onValueChange = { paramB = it },
                    label = { Text("Intervalo B") }, modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }
        } else if (selectedMethod == "Ponto Fixo" || selectedMethod == "Newton-Raphson") {
            OutlinedTextField(
                value = guess0, onValueChange = { guess0 = it },
                label = { Text("Chute Inicial (X0)") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        } else if (selectedMethod == "Secantes") {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = guess0, onValueChange = { guess0 = it },
                    label = { Text("Chute X0") }, modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = guess1, onValueChange = { guess1 = it },
                    label = { Text("Chute X1") }, modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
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

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            modifier = Modifier.fillMaxWidth().height(50.dp),
            onClick = {
                val tol = tolerance.toDoubleOrNull() ?: 0.001
                val maxIter = maxIterations.toIntOrNull() ?: 50

                val g0 = guess0.toDoubleOrNull() ?: 0.0
                val g1 = guess1.toDoubleOrNull() ?: 0.0
                val a = paramA.toDoubleOrNull() ?: 0.0
                val b = paramB.toDoubleOrNull() ?: 0.0

                try {
                    val fCalc: (Double) -> Double
                    val dfCalc: (Double) -> Double
                    val gCalc: (Double) -> Double

                    if (isCustomFunction) {
                        val exp = ExpressionBuilder(userFunctionText).variable("x").build()
                        fCalc = { x -> exp.setVariable("x", x).evaluate() }
                        dfCalc = { x -> val h = 0.000001; (fCalc(x + h) - fCalc(x)) / h }
                        gCalc = { x -> fCalc(x) + x }
                    } else {
                        fCalc = selectedFunction.f
                        dfCalc = selectedFunction.derivative
                        gCalc = selectedFunction.g
                    }

                    calculationResult = when (selectedMethod) {
                        "Bisseção" -> BissecaoMethod(a, b).findRoot(fCalc, tol, maxIter)
                        "Ponto Fixo" -> PontoFixoMethod(g0).findRoot(gCalc, tol, maxIter)
                        "Newton-Raphson" -> NewtonRahpsonMethod(g0, dfCalc).findRoot(fCalc, tol, maxIter)
                        "Secantes" -> SecantesMethod(g0, g1).findRoot(fCalc, tol, maxIter)
                        else -> null
                    }
                } catch (e: Exception) {
                    calculationResult = RootResult(0.0, 0, false, "Erro na sintaxe da função matemática!")
                }
            }
        ) {
            Text("Calcular Raiz", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        calculationResult?.let { result ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (result.success) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (result.success) "Sucesso!" else "Falha",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Raiz encontrada: ${String.format("%.5f", result.root)}")
                    Text("Iterações realizadas: ${result.iterationsTaken}")
                    if (!result.success && result.errorMessage != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Erro: ${result.errorMessage}", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}