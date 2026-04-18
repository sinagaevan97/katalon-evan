try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductToCart'('Sauce Labs Backpack')
    CustomKeywords.'pages.InventoryKeywords.openCart'()
    CustomKeywords.'pages.CartKeywords.proceedToCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.cancelCheckoutInformation'()
    CustomKeywords.'pages.CartKeywords.verifyProductVisibleInCart'('Sauce Labs Backpack')
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
