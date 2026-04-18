package pages

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import utils.TestObjectFactory

class CartKeywords {
    @Keyword
    def verifyProductVisibleInCart(String productName) {
        WebUI.verifyElementVisible(TestObjectFactory.byXpath("//div[@class='cart_item']//div[@class='inventory_item_name' and normalize-space(text())='${productName}']"))
    }

    @Keyword
    def removeProductFromCart(String productName) {
        WebUI.click(TestObjectFactory.byXpath("//div[@class='cart_item']//div[@class='inventory_item_name' and normalize-space(text())='${productName}']/ancestor::div[@class='cart_item']//button[contains(.,'Remove')]"))
    }

    @Keyword
    def verifyCartItemCount(int expectedCount) {
        int actualCount = WebUI.findWebElements(TestObjectFactory.byCss('.cart_item'), 10).size()
        assert actualCount == expectedCount : "Expected ${expectedCount} cart items but found ${actualCount}"
    }

    @Keyword
    def continueShopping() {
        WebUI.click(ObjectRepository.findTestObject('Cart/btn_continue_shopping'))
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Inventory/lbl_products_title'), 10)
    }

    @Keyword
    def proceedToCheckout() {
        WebUI.click(ObjectRepository.findTestObject('Cart/btn_checkout'))
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Checkout/input_first_name'), 10)
    }
}
