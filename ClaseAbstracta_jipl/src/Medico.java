//Clase hija de la clase abstracta Profesionista: Retoma el concepto y lo termina de especializar

public class Medico extends Profesionista {


    @Override
    public void trabajar() {
        System.out.println("Registrar su entrada");
        System.out.println("Revisar expedientes");
        System.out.println("Evaluar tratamiento");
        System.out.println("Atender Consultas");
        System.out.println("Registrar incidencias");
    }
}
