package com.mycompany.paquete2;

import com.mycompany.paquete1.ClaseOriginal;

public class ClaseExterna {

    ClaseOriginal objeto = new ClaseOriginal("Valor1", 2.5, 10);

    public void ClasseExterna() {
        // Acceso permitido (public)
        objeto.primerValor = "NuevoValor1";
    }
}
