package exercicio2e3;

public class Fornecedor extends Pessoa{
    private double valorCredito;
    private double valorDivida;

    public Fornecedor(String nome, String telefone, String endereco,  double valorCredito, double valorDivida){
        super(nome, telefone, endereco);
        setValorCredito(valorCredito);
        setValorDivida(valorDivida);

    }

    public double getSaldo(){
        return this.getValorCredito() - getValorDivida();
    }

    
    public double getValorCredito() {
        return valorCredito;
    }
    
    public double getValorDivida() {
        return valorDivida;
    }
    
    public void setValorCredito(double valorCredito) {
        if(valorCreditoIsValid(valorCredito)){
            this.valorCredito = valorCredito;
        }else{
            throw new Error("Valor de Cretido inválido");
        }
    }
    
    public void setValorDivida(double valorDivida) {
        if(valorDividaIsValid(valorDivida)){
            this.valorDivida = valorDivida;
        }else{
            throw new Error("Valor de divida inválido");
        }
    }

    private boolean valorCreditoIsValid(double valorCredito){
        if(valorCredito > 0){
            return true;
        }
        return false;
    }
    
    private boolean valorDividaIsValid(double valorDivida){
        if(valorDivida > 0){
            return true;
        }
        return false;
    }
}
