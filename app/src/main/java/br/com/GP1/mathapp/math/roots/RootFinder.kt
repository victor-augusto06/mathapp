package br.com.GP1.mathapp.math.roots

interface RootFinder{
    fun findRoot(
        function: (Double) -> Double,
        tolerance: Double,
        maxIterations : Int = 50
    ): RootResult
}
data class RootResult(
    val root: Double,
    val iterationsTaken: Int,
    val success: Boolean,
    val errorMessage: String? = null
)