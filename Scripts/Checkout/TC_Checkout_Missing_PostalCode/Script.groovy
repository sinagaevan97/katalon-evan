try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductToCart'('Sauce Labs Backpack')
    CustomKeywords.'pages.InventoryKeywords.openCart'()
    CustomKeywords.'pages.CartKeywords.proceedToCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.fillCustomerInformation'('Evan', 'Budi', '')
    CustomKeywords.'pages.CheckoutKeywords.continueCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.verifyCheckoutError'('Postal Code is required')
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
