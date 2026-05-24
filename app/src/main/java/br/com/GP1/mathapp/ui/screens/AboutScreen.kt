package br.com.GP1.mathapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manual do Usuário", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Guia de Métodos Matemáticos",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Veja abaixo as diretrizes de preenchimento e funcionamento para cada recurso disponível no MathApp.",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            ManualCategoryCard(
                title = "Raízes de Funções",
                methods = listOf(
                    "Bisseção" to "Necessita de um intervalo fechado [A, B] onde ocorra uma inversão de sinal da função (f(A) * f(B) < 0).",
                    "Ponto Fixo" to "Exige um Chute Inicial (X0). Transforma a equação original em uma função de iteração do tipo x = g(x).",
                    "Newton-Raphson" to "Exige um Chute Inicial (X0). Utiliza aproximações lineares por meio da derivada da função para convergência ultra rápida.",
                    "Secantes" to "Necessita de dois Chutes Iniciais (X0 e X1), eliminando a necessidade do cálculo explícito da derivada."
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            ManualCategoryCard(
                title = "Sistemas Lineares",
                methods = listOf(
                    "Eliminação de Gauss" to "Método direto que transforma a matriz original em triangular superior através de pivoteamento parcial.",
                    "Fatoração LU" to "Decompõe a matriz de coeficientes A em duas matrizes triangulares (L e U), simplificando resoluções subsequentes.",
                    "Jacobi" to "Método iterativo. Exige aproximação inicial (X0), Tolerância e número máximo de iterações. Isola os elementos da diagonal principal.",
                    "Gauss-Seidel" to "Método iterativo que acelera o Jacobi ao reutilizar as soluções obtidas dentro da própria iteração corrente."
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            ManualCategoryCard(
                title = "Ajuste de Curvas",
                methods = listOf(
                    "Regressão Linear" to "Calcula estatisticamente a melhor reta (y = ax + b) que se aproxima do conjunto de pontos fornecido.",
                    "Mínimos Quadrados (MMQ)" to "Exige os pares de coordenadas (X, Y) e a definição do Grau do Polinômio para ajustar curvas parabólicas ou polinomiais."
                )
            )
        }
    }
}

@Composable
fun ManualCategoryCard(title: String, methods: List<Pair<String, String>>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            methods.forEach { (methodName, description) ->
                Text(
                    text = "• $methodName:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = description,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(start = 12.dp, bottom = 4.dp)
                )
            }
        }
    }
}