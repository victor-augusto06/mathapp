package br.com.GP1.mathapp.math.roots
import kotlin.math.abs

class BissecaoMethod(
    private val a: Double,
    private val b: Double
): RootFinder {

    override fun findRoot(
        function: (Double) -> Double,
        tolerance: Double,
        maxIterations: Int
    ): RootResult{
        var currentA = a
        var currentB = b

        if (function(currentA)*function(currentB) >= 0){
            return RootResult(
                root = 0.0,
                success = false,
                iterationsTaken = 0,
                errorMessage = "O intervalo [a,b] não contém raiz garantida."
            )
        }
        var iteration = 0
        var root = currentA

        while (iteration < maxIterations){
            root = (currentA + currentB) / 2.0
            val fRoot = function(root)

            if(abs(fRoot)< tolerance ||
                 (currentB-currentA)/2.0 < tolerance){
                return RootResult(
                    root = root,
                    success = true,
                    iterationsTaken = iteration
                )
            }
            if (function(currentA) * fRoot <0) {
                currentB = root
            } else {
                currentA = root
            }
            iteration++
        }
        return RootResult(
            root = root,
            success = false,
            iterationsTaken = iteration,
            errorMessage = "Máximo de iterações atingido sem convergir."
        )
    }

}