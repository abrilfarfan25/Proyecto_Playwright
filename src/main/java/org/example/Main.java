package org.example;
import com.google.gson.JsonElement;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Main {
    public static void main(String[] args) {

        //Realiza flujo de agregado de un producto al carrito
        FlowCompra.ejecutarFlujo();
        //Realiza validaciones de login
        ValidationLogin.Validaciones();
        //Ordenamiento de productos
        SortValidation.validarOrdenamiento();

    }
}
