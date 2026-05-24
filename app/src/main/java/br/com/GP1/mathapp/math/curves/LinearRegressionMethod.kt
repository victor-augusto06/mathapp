package br.com.GP1.mathapp.math.curves

import kotlin.math.abs

class LinearRegressionMethod : CurveFitter {
    override fun fit(
        arrayX: DoubleArray,
        arrayY: DoubleArray
    ): CurveResult {

        if (arrayX.size != arrayY.size) {
            return CurveResult(
                coef = DoubleArray(0),
                equa = "",
                success = false,
                errorMessage = "Os arrays de X e Y devem ter o mesmo tamanho."
            )
        }

        val n = arrayX.size
        if (n < 2) {
            return CurveResult(
                coef = DoubleArray(0),
                equa = "",
                success = false,
                errorMessage = "São necessários pelo menos 2 pontos para traçar uma reta."
            )
        }

        var sumX = 0.0
        var sumY = 0.0
        var sumXY = 0.0
        var sumX2 = 0.0

        for (i in 0 until n) {
            sumX += arrayX[i]
            sumY += arrayY[i]
            sumXY += arrayX[i] * arrayY[i]
            sumX2 += arrayX[i] * arrayX[i]
        }

        val denominator = n * sumX2 - (sumX * sumX)
        if (denominator == 0.0) {
            return CurveResult(
                coef = DoubleArray(0),
                equa = "",
                success = false,
                errorMessage = "Todos os pontos de X são iguais. Impossível calcular a inclinação."
            )
        }

        val a = (n * sumXY - sumX * sumY) / denominator
        val b = (sumY - a * sumX) / n
        val sinalB = if (b < 0) "- ${abs(b)}" else "+ $b"
        val equacao = "y = ${a}x $sinalB"

        return CurveResult(
            coef = doubleArrayOf(a, b),
            equa = equacao,
            success = true
        )
    }
}