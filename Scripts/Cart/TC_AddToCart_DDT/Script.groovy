try {
    List<String> products = product_names.split(/\|/).collect { it.trim() }.findAll { !it.isEmpty() }

    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.InventoryKeywords.addProductsFromPipeSeparatedList'(product_names)
    CustomKeywords.'pages.InventoryKeywords.verifyCartBadgeCount'(products.size())
    CustomKeywords.'pages.InventoryKeywords.openCart'()
    CustomKeywords.'pages.CartKeywords.verifyCartItemCount'(products.size())

    products.each { String productName ->
        CustomKeywords.'pages.CartKeywords.verifyProductVisibleInCart'(productName)
    }
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
