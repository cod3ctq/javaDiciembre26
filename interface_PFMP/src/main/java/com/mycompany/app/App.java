/*----------------------------------------------------------------------------------------
 * Copyright (c) Microsoft Corporation. All rights reserved.
 * Licensed under the MIT License. See LICENSE in the project root for license information.
 *---------------------------------------------------------------------------------------*/

package com.mycompany.app;

public class App {
    public static void main(String[] args) {
        Albanil albanil = new Albanil();
        albanil.setNombre("Juan");
        albanil.setFechaNacimiento("15/06/1980");
        albanil.setNss("123456789");
        albanil.prepararColado();
        albanil.medir();
        albanil.contruirMuro();
        albanil.crearCastillos();
        Carpintero carpintero = new Carpintero();
        carpintero.setNombre("María");
        carpintero.setFechaNacimiento("20/09/1985");
        carpintero.setNss("987654321");
        carpintero.prepararMadera();
        carpintero.lijar();
        carpintero.pulir();
        carpintero.cortar();
        Mecanico mecanico = new Mecanico();
        mecanico.setNombre("Pedro");
        mecanico.setFechaNacimiento("10/12/1982");
        mecanico.setNss("456789123");
        mecanico.cambiarAceite();
        mecanico.soldar();
        mecanico.leerScanner();
        mecanico.manejar();
        AyudanteGeneral ayudante = new AyudanteGeneral();
        ayudante.setNombre("Ana");
        ayudante.setFechaNacimiento("05/03/1990");
        ayudante.setNss("321654987");
        ayudante.prepararMadera();
        ayudante.lijar();
        ayudante.pulir();
        ayudante.cortar();
        ayudante.cambiarAceite();
        ayudante.soldar();
        ayudante.leerScanner();
        ayudante.manejar();
        ayudante.prepararColado();
        ayudante.medir();
        ayudante.contruirMuro();
        ayudante.crearCastillos();
    }
}
