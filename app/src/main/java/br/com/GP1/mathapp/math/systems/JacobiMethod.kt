package br.com.GP1.mathapp.math.systems

import kotlin.math.abs

class JacobiMethod(
    private val maxIterations: Int,
    private val tolerance: Double,
    private val guess: DoubleArray
):LinearSystemSolver {
    override fun solve(
        matrizA: Array<DoubleArray>,
        vetorB: DoubleArray): LinearResult {

        val n = vetorB.size
        var currentX = guess.clone()
        val nextX = DoubleArray(n)
        var iterations = 0

        while (iterations < maxIterations){

            for(i in 0 until n){
                if(matrizA[i][i] == 0.0){
                    return LinearResult(
                        vet = DoubleArray(0),
                        success = false,
                        iterationsTaken = iterations,
                        errorMessage = "Divisão por zero detectada na diagonal principal."
                    )
                }

                var soma = 0.0
                for (j in 0 until n){
                    if(i != j){
                        soma += matrizA[i][j] * currentX[j]
                    }
                }
                nextX[i] = (vetorB[i] - soma) / matrizA[i][i]
            }

            var maxDiff = 0.0
            for (i in 0 until n ){
                val diff = abs(nextX[i]-currentX[i])
                if(diff > maxDiff){
                    maxDiff = diff
                }
            }
            if(maxDiff < tolerance){
                return LinearResult(
                    vet = nextX.clone(),
                    success = true,
                    iterationsTaken = iterations
                )
            }

            for (i in 0 until n){
                currentX[i] = nextX[i]
            }

            iterations++
        }

        return LinearResult(
            vet = currentX,
            success = false,
            iterationsTaken = iterations,
            errorMessage = "O número máximo de iterações foi atingido!"
        )
    }
}