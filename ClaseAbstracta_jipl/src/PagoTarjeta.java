import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class PagoTarjeta extends MetodoPago {

    String numeroTarjeta;
    String nip;

    public PagoTarjeta(double montoporPagar, String numeroTarjeta, String nip) {
        super(montoporPagar);
        this.numeroTarjeta = numeroTarjeta;
        this.nip = nip;
    }

    @Override
    public boolean procesarPago() {
        boolean pagado = false;
        // que la cuenta exista
        NumeroCuenta cuenta = buscarCuenta(numeroTarjeta);
        System.out.println(cuenta);
        if (cuenta == null){ //si no existe
            System.out.println("Pago RECHAZADO :c" );
        } else if (cuenta.getStatus()!= '1') { // que este encendida : status ==
            System.out.println("Pago rechazado, cuenta desactivada");
        } else if (cuenta.getSaldo() < montoporPagar) {
            System.out.println("Pago rechazado, saldo insuficiente");
        }else { // hacer el pago
            //                53                 53.12
            cuenta.setSaldo((int) (cuenta.getSaldo() - montoporPagar));

            System.out.println("Pago procesado correctamente!!!");
            System.out.println("$: " + montoporPagar);
            pagado = true;

        }
        // Si esta encendida : status = 1
        // que me alcance el saldo
        // procesar el pago

        return pagado;
    }

    public NumeroCuenta buscarCuenta(String numeroTarjeta) {
        File file = new File("C:\\Users\\ivanj\\Downloads\\Cuentas.txt");
        String linea;
        String[] datos; //Guarda los datos de cada linea por indices dentro de un array
        NumeroCuenta cuenta = null; // dummy, aux

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            while ((linea = br.readLine()) != null) {
                datos=linea.split(",");
                // Validar si el numero de tarjeta actual coincide con el que me dieron a buscar
                if (datos[0].equals(numeroTarjeta)) {
                    cuenta = new NumeroCuenta(datos[0], datos[1], datos[2], Integer.parseInt(datos[3]), datos[4].charAt(0));
                    break; // Corta las iteraciones di ya encontre a la cuenta

                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return cuenta;
    }
}
