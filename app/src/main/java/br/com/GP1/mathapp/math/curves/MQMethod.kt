package br.com.GP1.mathapp.math.curves

import br.com.GP1.mathapp.math.systems.GaussPivotEliminationMethod
import kotlin.math.pow

class LeastSquaresMethod(
    private val degree: Int
) : CurveFitter {

    override fun fit(
        arrayX: DoubleArray,
        arrayY: DoubleArray
    ): CurveResult {

        val n = arrayX.size

        if (arrayX.size != arrayY.size) {
            return CurveResult(
                coef = DoubleArray(0), equa = "", success = false,
                errorMessage = "Os arrays de X e Y devem ter o mesmo tamanho."
            )
        }
        if (n <= degree) {
            return CurveResult(
                coef = DoubleArray(0), equa = "", success = false,
                errorMessage = "É necessário ter mais pontos do que o grau do polinômio."
            )
        }

        val m = degree + 1
        val matrizA = Array(m) { DoubleArray(m) }
        val vetorB = DoubleArray(m)

        for (i in 0 until m) {
            for (j in 0 until m) {
                var sumA = 0.0
                for (k in 0 until n) {
                    sumA += arrayX[k].pow(i + j)
                }
                matrizA[i][j] = sumA
            }

            var sumB = 0.0
            for (k in 0 until n) {
                sumB += arrayY[k] * arrayX[k].pow(i)
            }
            vetorB[i] = sumB
        }

        val solver = GaussPivotEliminationMethod()
        val resultadoSistema = solver.solve(matrizA, vetorB)

        if (!resultadoSistema.success) {
            return CurveResult(
                coef = DoubleArray(0), equa = "", success = false,
                errorMessage = "Falha ao resolver o sistema do MMQ: ${resultadoSistema.errorMessage}"
            )
        }

        val coeficientes = resultadoSistema.vet
        val construtorEquacao = StringBuilder("y = ")

        for (i in coeficientes.indices.reversed()) {
            val valor = coeficientes[i]
            val numeroFormatado = String.format("%.3f", Math.abs(valor))

            val sinal = if (i == coeficientes.lastIndex) {
                if (valor < 0) "-" else ""
            } else {
                if (valor < 0) " - " else " + "
            }

            val termoX = when (i) {
                0 -> ""
                1 -> "x"
                else -> "x^$i"
            }

            construtorEquacao.append("$sinal$numeroFormatado$termoX")
        }

        return CurveResult(
            coef = coeficientes,
            equa = construtorEquacao.toString().trim(),
            success = true
        )
    }
}