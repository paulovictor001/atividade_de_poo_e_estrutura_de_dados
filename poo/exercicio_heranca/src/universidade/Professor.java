package universidade;

public class Professor extends Pessoa{
    String especialidade;
    float salario;

    void receberAumento(float aumentoSalarial){
        if (this.aumentoIsValid(aumentoSalarial)){
            salario += aumentoSalarial;
        }
        else{
            throw new Error("Valor do aumaneto salariál inválido");
        }
    }

    private boolean aumentoIsValid(float aumentoSalarial){
        if(aumentoSalarial > 0){
            return true;
        }
        return false;
    }
}
