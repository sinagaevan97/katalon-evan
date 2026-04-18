import config.TestConfig

try {
    List<String> products = ['Sauce Labs Backpack', 'Sauce Labs Bike Light']

    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductsFromPipeSeparatedList'(products.join('|'))
    CustomKeywords.'pages.InventoryKeywords.openCart'()
    CustomKeywords.'pages.CartKeywords.proceedToCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.fillCustomerInformation'(TestConfig.FIRST_NAME, TestConfig.LAST_NAME, TestConfig.POSTAL_CODE)
    CustomKeywords.'pages.CheckoutKeywords.continueCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.verifyOverviewLoaded'()
    products.each { String productName ->
        assert com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords.verifyTextPresent(productName, false)
    }
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
