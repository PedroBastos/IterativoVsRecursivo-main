public class Fatorial {
    
    // Método Interativo: utiliza um laço for para o cálculo
    public long calcularIterativo(int n) {
        if (n < 0) return -1; // Tratamento para números negativos
        
        long resultado = 1;
        // Corrigido de 'inl' para 'int'
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // Método Recursivo: a função chama a ela mesma
    public long calcularRecursivo(int n) {
        if (n < 0) return -1; // Tratamento para números negativos
        
        // Caso base: o fatorial de 0 ou 1 é sempre 1
        if (n <= 1) {
            return 1;
        }
        
        // n! = n * (n-1)!
        return n * calcularRecursivo(n - 1);
    }
}