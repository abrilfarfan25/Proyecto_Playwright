package org.example;

import com.microsoft.playwright.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ValidationLogin {

    public static void Validaciones() {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(600)
            );

            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            page.navigate("https://www.saucedemo.com/");

            // ------ VALIDACIÓN LOGIN INCORRECTO -----
            page.locator("[data-test='username']").fill("mal_usuario");
            page.locator("[data-test='password']").fill("mal_pass");
            page.locator("[data-test='login-button']").click();

            assertThat(page.locator("[data-test='error']"))
                    .hasText("Epic sadface: Username and password do not match any user in this service");
            System.out.println("Validación de credenciales incorrectas OK");


            // ----- VALIDACIÓN CAMPOS VACÍOS -----
            page.reload(); // limpiar página volviendo al login
            page.locator("[data-test='login-button']").click();  // dejar ambos vacíos

            assertThat(page.locator("[data-test='error']"))
                    .hasText("Epic sadface: Username is required");

            System.out.println("Validación usuario requerida OK");

            page.reload();
            page.locator("[data-test='username']").fill("standard_user");
            page.locator("[data-test='login-button']").click();

            assertThat(page.locator("[data-test='error']"))
                    .hasText("Epic sadface: Password is required");

            System.out.println("Validación contraseña requerida OK");


        }
    }
}
