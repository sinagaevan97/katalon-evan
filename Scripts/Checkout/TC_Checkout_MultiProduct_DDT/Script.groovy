import config.TestConfig

try {
    List<String> products = product_names.split(/\|/).collect { it.trim() }.findAll { !it.isEmpty() }

    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductsFromPipeSeparatedList'(product_names)
    CustomKeywords.'pages.InventoryKeywords.openCart'()
    CustomKeywords.'pages.CartKeywords.verifyCartItemCount'(products.size())
    CustomKeywords.'pages.CartKeywords.proceedToCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.fillCustomerInformation'(TestConfig.FIRST_NAME, TestConfig.LAST_NAME, TestConfig.POSTAL_CODE)
    CustomKeywords.'pages.CheckoutKeywords.continueCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.verifyOverviewLoaded'()
    products.each { String productName ->
        assert com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords.verifyTextPresent(productName, false)
    }
    CustomKeywords.'pages.CheckoutKeywords.finishCheckout'()
    CustomKeywords.'pages.CheckoutKeywords.verifyCheckoutComplete'()
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
