try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.sortByVisibleText'('Price (low to high)')
    CustomKeywords.'pages.InventoryKeywords.openProductDetail'('Sauce Labs Onesie')
    CustomKeywords.'pages.InventoryKeywords.verifyProductDetailVisible'('Sauce Labs Onesie')
    CustomKeywords.'pages.InventoryKeywords.clickBackToProducts'()
    CustomKeywords.'pages.InventoryKeywords.verifyPricesSortedAscending'()
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
