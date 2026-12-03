/*----------------------------------------------------------------------------------------
 * Copyright (c) Microsoft Corporation. All rights reserved.
 * Licensed under the MIT License. See LICENSE in the project root for license information.
 *---------------------------------------------------------------------------------------*/

package com.mycompany.paquete1;

public class App {
    public static void main(String[] args) {
        ClaseOriginal objeto = new ClaseOriginal("Valor1", 2.5, 10);
        objeto.primerValor = "NuevoValor1"; // Acceso permitido (public)
        objeto.segundoValor = 3.5; // Acceso permitido (protected)
    }
}
