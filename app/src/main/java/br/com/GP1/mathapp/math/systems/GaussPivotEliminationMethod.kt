package br.com.GP1.mathapp.math.systems

import kotlin.math.abs

class GaussPivotEliminationMethod : LinearSystemSolver {
    override fun solve(
        matrizA: Array<DoubleArray>,
        vetorB: DoubleArray
    ): LinearResult {

        val n = vetorB.size
        val b = vetorB.clone()
        val a = matrizA.map { it.clone() }.toTypedArray()

        for (k in 0 until n - 1) {
            var maxIndex = k

            for (i in k + 1 until n) {
                if (abs(a[i][k]) > abs(a[maxIndex][k])) {
                    maxIndex = i
                }
            }

            if (maxIndex != k) {
                val tempA = a[k]
                val tempB = b[k]

                a[k] = a[maxIndex]
                b[k] = b[maxIndex]

                a[maxIndex] = tempA
                b[maxIndex] = tempB
            }

            if (a[k][k] == 0.0) {
                return LinearResult(
                    vet = DoubleArray(0),
                    success = false,
                    iterationsTaken = 0,
                    errorMessage = "O sistema singular não tem solução unica!"
                )
            }

            for (i in k + 1 until n) {
                val m = a[i][k] / a[k][k]
                a[i][k] = 0.0
                for (j in k + 1 until n) {
                    a[i][j] = a[i][j] - m * a[k][j]
                }
                b[i] = b[i] - m * b[k]
            }
        }

        if (a[n - 1][n - 1] == 0.0) {
            return LinearResult(
                vet = DoubleArray(0),
                success = false,
                iterationsTaken = 0,
                errorMessage = "O sistema singular não tem solução unica!"
            )
        }

        val x = DoubleArray(n)
        x[n - 1] = b[n - 1] / a[n - 1][n - 1]

        for (i in n - 2 downTo 0) {
            var soma = b[i]
            for (j in i + 1 until n) {
                soma -= a[i][j] * x[j]
            }
            x[i] = soma / a[i][i]
        }

        return LinearResult(
            vet = x,
            success = true,
            iterationsTaken = 0
        )
    }
}