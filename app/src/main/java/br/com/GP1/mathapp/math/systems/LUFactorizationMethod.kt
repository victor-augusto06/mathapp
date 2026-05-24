package br.com.GP1.mathapp.math.systems

class LUFactorizationMethod: LinearSystemSolver {
    override fun solve(
        matrizA: Array<DoubleArray>,
        vetorB: DoubleArray
    ): LinearResult {
        val n = vetorB.size
        val L = Array(n) { DoubleArray(n) }
        val U = Array(n) { DoubleArray(n) }
        val y = DoubleArray(n)
        val x = DoubleArray(n)

        for (i in 0 until n){
            L[i][i] = 1.0
            for (k in i until n){
                var soma = 0.0
                for (j in 0 until i){
                    soma += L[i][j] * U[j][k]
                }
                U[i][k] = matrizA[i][k] - soma
            }
            if(U[i][i]==0.0){
                return LinearResult(
                    vet = DoubleArray(0),
                    success = false,
                    iterationsTaken = 0,
                    errorMessage = "O sistema singular não tem solução unica!"
                )
            }
            for (k in i + 1 until n){
                var soma = 0.0
                for (j in 0 until i){
                    soma += L[k][j] * U[j][i]
                }
                L[k][i] = (matrizA[k][i] - soma) / U[i][i]
            }
        }
        for (i in 0 until n){
            var soma = 0.0
            for(j in 0 until i){
                soma += L[i][j] * y[j]
            }
            y[i] = vetorB[i] - soma
        }
        for (i in n - 1 downTo 0){
            var soma = 0.0
            for(j in i+1 until n){
                soma+=U[i][j]*x[j]
            }
            x[i] = (y[i] - soma) / U[i][i]
        }
        return LinearResult(
            vet = x,
            success = true,
            iterationsTaken = 0
        )
    }
}