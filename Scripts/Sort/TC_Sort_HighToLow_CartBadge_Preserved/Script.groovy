try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductsFromPipeSeparatedList'('Sauce Labs Backpack|Sauce Labs Bike Light')
    CustomKeywords.'pages.InventoryKeywords.verifyCartBadgeCount'(2)
    CustomKeywords.'pages.InventoryKeywords.sortByVisibleText'('Price (high to low)')
    CustomKeywords.'pages.InventoryKeywords.verifyPricesSortedDescending'()
    CustomKeywords.'pages.InventoryKeywords.verifyCartBadgeCount'(2)
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
