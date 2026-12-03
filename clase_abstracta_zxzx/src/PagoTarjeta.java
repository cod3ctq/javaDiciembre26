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

        Cuenta cuenta = buscarCuenta(numTarjeta);
        if(cuenta==null){ //si no existe
            System.out.println("Pago rechazado");
        }else if(cuenta.getStatus()!='1'){ // que este encendida  : status == 1
            System.out.println("Pago rechadazo, cuenta desactivada");
        }else if(cuenta.getSaldo() < montoPorPagar){ // que me alcance el saldo
            System.out.println("Pago rechazado, saldo insuficiente");
        }else{ //hacer el pago
            cuenta.setSaldo( (int) (cuenta.getSaldo() - montoPorPagar));

            System.out.println("Pago procesado correctamente!");
            System.out.println("$: "+montoPorPagar);
            pagado = true;
        }

        return pagado;
    }


    public Cuenta buscarCuenta(String numTarjeta){

        File file = new File("C:\\Users\\César\\Desktop\\cuentas.txt");
        String linea;
        String[] datos; //Guardar los datos de cada linea, separados por indices dentro de un array
        Cuenta cuenta = null; //dummy, aux
        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            while( (linea = br.readLine()) !=null){
                //        0              1       2     3  4
                //[5901234567890123,5901234567,1648,22000,1]
                datos = linea.split(",");
                //validar si el numTarjeta actual coincide con el que me dieron a buscar
                if(datos[0].equals(numTarjeta)){
                    cuenta = new Cuenta(datos[0],
                                       datos[1],
                                       datos[2],
                                       Integer.parseInt(datos[3]),
                            datos[4].charAt(0));
                    break; //Corta las iteraciones si ya encontre a la cuenta
                }
            }

        }catch(Exception ex){
            ex.printStackTrace();
        }

        return cuenta;
    }

}
