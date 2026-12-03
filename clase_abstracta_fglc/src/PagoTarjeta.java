import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class PagoTarjeta extends MetodoPago{

    String numTarjeta;
    String nip;

    public PagoTarjeta(double montoPorPagar, String numTarjeta, String nip) {
        super(montoPorPagar);
        this.numTarjeta = numTarjeta;
        this.nip = nip;
    }

    @Override
    public boolean procesarPago() {
        boolean pagado = false;

        //que la cuenta exista
        Cuenta cuenta = buscarCuenta(numTarjeta,nip);
        if (cuenta==null){//si no existe
            System.out.println("Pago rechazado");
        }else if (cuenta.getStatus()!='1'){ //que este encendida : Status == 1
            System.out.println("Pago rechazado, cuenta desactivada");
        } else if (cuenta.getSaldo()< montoPorPagar){//que me alcance el saldo
            System.out.println("Pago rechazado saldo insuficiente");
        }else{//hacer el pago
            cuenta.setSaldo((int) (cuenta.getSaldo()- montoPorPagar));
            System.out.println("Pago aprobado");
            System.out.println("$: "+montoPorPagar);
            pagado = true;
        }

        return pagado;
    }
    public Cuenta buscarCuenta(String numTarjeta,String nip){
        File file = new File ("C:\\Users\\loren\\Desktop\\Cuentas.txt");
        String linea;
        String[] datos;//Guarda los datos de cada linea , separados por indices dentro de un array
        Cuenta cuenta = null; //dummy, aux
        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            while ((linea = br.readLine())   !=null){
                //      0             1         2     3   4
                //[5901234567890123,5901234567,1648,22000,1]
                datos = linea.split(",");

                //Validar si el numero de tarjeta actual coincide con el numero que em dieron a buscar.
                if (datos[0].equals(numTarjeta) && datos[2].equals(nip)){
                    cuenta = new Cuenta(datos[0],datos[1],datos[2],Integer.parseInt(datos[3]),datos[4].charAt(0) );

                    break;//Corta las interacciones si ya encontre a la cuenta
                }
            }
        }catch (Exception ex){ex.printStackTrace();

        }
        return cuenta;
    }
}
