public class SistemaSeguro {
    public static void main(String[] args) {
        Pessoa cliente = new Pessoa("Henrique", 22, true);
        CalculadoraSeguro maquininha = new CalculadoraSeguro();
        maquininha.AnalizarSeguro(cliente);
    }
}
