//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Transporte publicoPrivado = new Transporte();

        Auto t1 = new Auto();
        t1.setConductor("Matias");
        t1.setNumPermiso("Ab266051cd");
        t1.setNumPlaca("Bk582rk4");

        t1.kilometros();
        t1.resistencia();
        t1.todoTerreno();

        Barco t2 = new Barco();

        t2.setConductor("Liam");
        t2.setNumPermiso("RT8566BJ");
        t2.setNumPlaca("AS26051jl");

        t2.mercancia();
        t2.millas();
        t2.pesca();

        Avion t3 = new Avion();

        t3.setConductor("Nahum");
        t3.setNumPermiso("IT2656BL");
        t3.setNumPlaca("MK0051jT");

        t3.kilometros();
        t3.pies();
        t3.personalVuelo();

        TransporteAmfibio t4 = new TransporteAmfibio();
        t4.setConductor("Nahum");
        t4.setNumPermiso("IT2656BL");
        t4.setNumPlaca("MK0051jT");

        t4.kilometros();
        t4.pies();
        t4.personalVuelo();
        t4.mercancia();
        t4.millas();
        t4.pesca();
        t4.kilometros();
        t4.resistencia();
        t4.todoTerreno();



    }
}