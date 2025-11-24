package org.example;
import com.microsoft.playwright.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class SortValidation {

    public static void validarOrdenamiento() {

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300)
            );

            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            page.navigate("https://www.saucedemo.com/");

            // ---- LOGIN ------
            page.locator("[data-test='username']").fill("standard_user");
            page.locator("[data-test='password']").fill("secret_sauce");
            page.locator("[data-test='login-button']").click();

            // ----- Ordenamiento A-Z
            page.locator("[data-test='product-sort-container']").selectOption("az");
            List<String> nombresAZ = page.locator(".inventory_item_name").allTextContents();
            List<String> ordenadoAZ = new ArrayList<>(nombresAZ);
            Collections.sort(ordenadoAZ);
            assert nombresAZ.equals(ordenadoAZ) : "Error: la lista no está en orden A-Z";
            System.out.println("Ordenamiento A-Z validado correctamente");


            // ----- Ordenamiento Z-A
            page.locator("[data-test='product-sort-container']").selectOption("za");
            List<String> nombresZA = page.locator(".inventory_item_name").allTextContents();
            List<String> ordenadoZA = new ArrayList<>(nombresZA);
            Collections.sort(ordenadoZA, Collections.reverseOrder());
            assert nombresZA.equals(ordenadoZA) : "Error: la lista no está en orden Z-A";
            System.out.println("Ordenamiento Z-A validado correctamente");

        }
    }
}
