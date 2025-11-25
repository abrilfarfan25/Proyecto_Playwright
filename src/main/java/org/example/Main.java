package org.example;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Main {
    public static void main(String[] args) {

        //Realiza flujo de agregado de un producto al carrito
        AgregarProductoCarrito.ejecutarFlujo();
        //Realiza validaciones de login
        ValidationLogin.Validaciones();
        //Ordenamiento de productos
        SortValidation.validarOrdenamiento();

    }
}
