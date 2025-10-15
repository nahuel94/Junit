import org.example.Calculadora;
import org.example.CuentaBancaria;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class CalculadoraTest {
    @Test
    public void testSumar(){
        Calculadora calculadora = new Calculadora();
        int resultado = calculadora.sumar(2,3);
        assertEquals(5, resultado);
    }
    @Test
    public void testDividir(){
        Calculadora calculadora = new Calculadora();
        int resultado = calculadora.division(10,2);
        assertEquals(5, resultado);
    }
    @Test
    public void testDividirPorCero(){
        Calculadora calculadora = new Calculadora();
        Exception exception = assertThrows(IllegalArgumentException.class,()->{
            calculadora.division(10,0);
        });
        assertEquals("No se pude dividir por cero",exception.getMessage());
    }


}
