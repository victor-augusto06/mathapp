package br.com.GP1.mathapp.math.roots
import kotlin.math.abs

class PontoFixoMethod (
    private val guess: Double
): RootFinder {
    override fun findRoot(
        function: (Double) -> Double,
        tolerance: Double,
        maxIterations: Int
    ): RootResult {
        var currentX  =  guess
        var countIterations = 0

        while (countIterations < maxIterations){
            val novoX = function(currentX)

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