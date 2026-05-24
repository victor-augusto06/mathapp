package br.com.GP1.mathapp.math.curves

interface CurveFitter {
    fun fit(
        arrayX: DoubleArray,
        arrayY: DoubleArray
    ): CurveResult
}
data class CurveResult(
    val coef: DoubleArray,
    val equa: String,
    val success: Boolean,
    val errorMessage: String? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as CurveResult

        if (success != other.success) return false
        if (!coef.contentEquals(other.coef)) return false
        if (equa != other.equa) return false
        if (errorMessage != other.errorMessage) return false

        return true
    }

    override fun hashCode(): Int {
        var result = success.hashCode()
        result = 31 * result + coef.contentHashCode()
        result = 31 * result + equa.hashCode()
        result = 31 * result + (errorMessage?.hashCode() ?: 0)
        return result
    }
}