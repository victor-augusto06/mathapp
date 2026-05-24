package br.com.GP1.mathapp.math.roots

import kotlin.math.abs

class SecantesMethod(
    private val guess0: Double,
    private val guess1: Double
): RootFinder {
    override fun findRoot(
        function: (Double) -> Double,
        tolerance: Double,
        maxIterations: Int
    ): RootResult {
        var currentX0 = guess0
        var currentX1 = guess1
        var countIterations = 0

        while (countIterations < maxIterations){

            val fX0 = function(currentX0)
            val fX1 = function(currentX1)


            if ((fX1 - fX0) == 0.0){
                return RootResult(
                    root = currentX1,
                    iterationsTaken = countIterations,
                    success = false,
                    errorMessage = "Os valores de f(x) não podem ser iguais!"
                )
            }

            val novoX = currentX1 - (fX1 * (currentX1 - currentX0) / (fX1 - fX0))

            if( abs(novoX - currentX1) < tolerance){
                return RootResult(
                    root = novoX,
                    success = true,
                    iterationsTaken = countIterations
                )
            }

            currentX0 = currentX1
            currentX1 = novoX
            countIterations++
        }

        return RootResult(
            root = currentX1,
            success = false,
            iterationsTaken = countIterations,
            errorMessage = "O limite de iterações foi atingido!"
        )
    }
}