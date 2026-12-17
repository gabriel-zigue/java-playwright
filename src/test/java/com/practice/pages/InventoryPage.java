package com.practice.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class InventoryPage {

    private final Page page;

    public InventoryPage(Page page) {
        this.page = page;
    }

    public Locator items() {
        return page.getByTestId("inventory-item");
    }

    public Locator cartIcon() {
        return page.getByTestId("shopping-cart-link");
    }

    public void addToCart(String productName) {
        items()
            .filter(new Locator.FilterOptions().setHasText(productName))
            .getByRole(AriaRole.BUTTON, 
                new Locator.GetByRoleOptions().setName("Add to cart"))
            .click();
    }

    public void goToCart() {
        cartIcon().click();
    }

}
