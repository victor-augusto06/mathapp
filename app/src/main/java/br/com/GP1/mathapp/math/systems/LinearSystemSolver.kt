package br.com.GP1.mathapp.math.systems

interface LinearSystemSolver {
    fun solve(
        matrizA: Array<DoubleArray>,
        vetorB: DoubleArray
    ): LinearResult
}
data class LinearResult(
    val vet: DoubleArray,
    val success: Boolean,
    val iterationsTaken: Int = 0,
    val errorMessage: String? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as LinearResult

        if (success != other.success) return false
        if (iterationsTaken != other.iterationsTaken) return false
        if (!vet.contentEquals(other.vet)) return false
        if (errorMessage != other.errorMessage) return false

        return true
    }

    override fun hashCode(): Int {
        var result = success.hashCode()
        result = 31 * result + iterationsTaken
        result = 31 * result + vet.contentHashCode()
        result = 31 * result + (errorMessage?.hashCode() ?: 0)
        return result
    }
}