//Nome: Guilherme Janunzzi - RM: 558461

import br.com.fiap.Apdex;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApdexTest {

    private Apdex apdex;

    @BeforeEach
    public void arrage(){
        this.apdex = new Apdex();
    }

    @Test
    public void validarApdexExelente(){
        //act
        float resultado = apdex.calcular( 530038,1000, 558461);
        //assert
        assertEquals(0.95, resultado, 0.01);
    }

    @Test
    public void validarApdexBom(){
        //act
        float resultado = apdex.calcular( 496030,2000, 558461);
        //assert
        assertEquals(0.89, resultado, 0.01);
    }

    @Test
    public void validarApdexRazoavel(){
        //act
        float resultado = apdex.calcular( 445269,3000, 558461);
        //assert
        assertEquals(0.80, resultado, 0.01);
    }

    @Test
    public void validarApdexRuim(){
        //act
        float resultado = apdex.calcular( 327492,4000, 558461);
        //assert
        assertEquals(0.59, resultado, 0.01);
    }

    @Test
    public void validarApdexInaceitavel(){
        //act
        float resultado = apdex.calcular( 254392,5000, 558461);
        //assert
        assertEquals(0.46, resultado, 0.01);
    }
}
