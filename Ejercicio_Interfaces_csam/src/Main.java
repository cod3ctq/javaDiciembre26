//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Transporte t1 = new Transporte("Carro",4);
        ITerrestre t2 = new Auto("camaro",4,3000.400);
        t2.conducir();

        IAcuatico t3= new Barco("yate",16,1500.100);


    }
}