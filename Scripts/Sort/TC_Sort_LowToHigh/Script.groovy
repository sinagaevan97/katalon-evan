try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.sortByVisibleText'('Price (low to high)')
    CustomKeywords.'pages.InventoryKeywords.verifyPricesSortedAscending'()
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
