//Clase hija de la clase abstracta : Retoma el concepto y lo termina de especializar

public class Medico extends Profesionista{


    @Override
    public void trabajar(){
        System.out.println("Registtrar su entrada ");
        System.out.println("Revisar expedientes");
        System.out.println("Evaluar tratamientos");
        System.out.println("Agendar consultas");
        System.out.println("Registrar incidencias");
    }

}
