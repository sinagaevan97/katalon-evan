try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductToCart'('Sauce Labs Backpack')
    CustomKeywords.'pages.InventoryKeywords.openCart'()
    CustomKeywords.'pages.CartKeywords.continueShopping'()
    CustomKeywords.'pages.InventoryKeywords.verifyCartBadgeCount'(1)
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
