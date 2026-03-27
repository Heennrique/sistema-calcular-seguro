public class CalculadoraSeguro {
    public void AnalizarSeguro(Pessoa p){


        if (p.getIdade() <18){
            System.out.println("Proibido!");
            return;
        }
        System.out.println("Analisando seguro para " + p.getNome());
        if (p.getIdade() <=25){
            System.out.println("Seguro do carro: (R$3.000).");
            if (p.getIsEstudante()){
                System.out.println("Bônus Estudante: Desconto de R$ 500! (Paga R$ 2.500).");
            }
        }
        else{
            System.out.println("Seguro padrao: 3.000.");
        }
    }
}