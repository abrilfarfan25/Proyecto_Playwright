package org.example;

import com.microsoft.playwright.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.nio.file.Paths;

public class AgregarProductoCarrito {

    public static void ejecutarFlujo() {
        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(900)
            );

            BrowserContext context = browser.newContext();
            Page page = context.newPage(); //Representa la pagina en su totalidad

            // ----- LOGIN -----
            page.navigate("https://www.saucedemo.com/");
            page.locator("[data-test='username']").fill("standard_user");
            page.locator("[data-test='password']").fill("secret_sauce");
            page.locator("[data-test='login-button']").click();
            assertThat(page.locator(".inventory_list")).isVisible();
            System.out.println("Login successful!");

            // ----- SELECCIONAR PRIMER PRODUCTO -----
            String productName = page.textContent(".inventory_item_name");
            page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();
            page.locator("[data-test='shopping-cart-link']").click();

            // ----- VALIDAR PRODUCTO -----
            assertThat(page.locator(".cart_item .inventory_item_name")).hasText(productName);

            // ----- SCREENSHOT -----
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get("cart_screenshot.png")));

            // ----- LOGOUT -----
            page.locator("#react-burger-menu-btn").click();
            page.locator("[data-test='logout-sidebar-link']").click();
        }
    }
}
