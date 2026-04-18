try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductsFromPipeSeparatedList'('Sauce Labs Backpack|Sauce Labs Bike Light')
    CustomKeywords.'pages.InventoryKeywords.openCart'()
    CustomKeywords.'pages.CartKeywords.removeProductFromCart'('Sauce Labs Bike Light')
    CustomKeywords.'pages.CartKeywords.verifyCartItemCount'(1)
    CustomKeywords.'pages.CartKeywords.verifyProductVisibleInCart'('Sauce Labs Backpack')
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
