package br.com.GP1.mathapp.math.roots

import kotlin.math.abs

class NewtonRahpsonMethod(
    private val guess: Double,
    private val derivative: (Double) -> Double
): RootFinder {
    override fun findRoot(
        function: (Double) -> Double,
        tolerance: Double,
        maxIterations: Int
    ): RootResult {
        var currentX  =  guess
        var countIterations = 0

        while (countIterations < maxIterations){

            val novoX = currentX - (function(currentX) / derivative(currentX))

            if (derivative(currentX) == 0.0){
                return RootResult(
                    root = currentX,
                    iterationsTaken = countIterations,
                    success = false,
                    errorMessage = "A derivada da função original não pode ser 0."
                )
            }

            if( abs(novoX - currentX) < tolerance){
                return RootResult(
                    root = novoX,
                    success = true,
                    iterationsTaken = countIterations
                )
            }

            currentX = novoX
            countIterations++
        }

        return RootResult(
            root = currentX,
            success = false,
            iterationsTaken = countIterations,
            errorMessage = "O limite de iterações foi atingido!"
        )
    }
}