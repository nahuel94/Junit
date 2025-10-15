import org.example.CuentaBancaria;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CuentaBancariaTest {
    @Test
    public void retirarDineroFalla(){
        CuentaBancaria cuentaBancaria = new CuentaBancaria();
        cuentaBancaria.agregarDinero(500);

        Exception exception = assertThrows(IllegalArgumentException.class, () ->{cuentaBancaria.quitarDinero(600);});

        // 2. Imprimimos el mensaje de confirmación de captura exitosa.
        System.out.println("✅ PRUEBA EXITOSA: Se capturó correctamente la excepción con el mensaje: " + exception.getMessage());
        System.out.println("   (La prueba pasó porque la falla fue la esperada).");

        assertEquals(500,cuentaBancaria.getCuentaBancaria(),"El saldo debe ser 500 despues del intento fallido");
    }
    @Test
    public void retirarDineroNoFalla(){
        CuentaBancaria cuentaBancaria = new CuentaBancaria();
        cuentaBancaria.agregarDinero(600);

        int montoRetiro = 500;
        int saldoEsperado = 600 - montoRetiro;

       cuentaBancaria.quitarDinero(500);

       assertEquals(saldoEsperado,cuentaBancaria.getCuentaBancaria(), "El saldo debe ser 100 depues del retiro de 500.");

    }
}
