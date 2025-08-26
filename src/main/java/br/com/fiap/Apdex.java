//Nome: Guilherme Janunzzi - RM: 558461

package br.com.fiap;

public class Apdex {

    public float calcular(float satisfatorio, float toleravel, float amostras){
        return (satisfatorio + (toleravel/2)) / amostras;
    }
}
