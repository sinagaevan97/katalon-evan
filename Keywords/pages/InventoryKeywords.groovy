package pages

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

import utils.TestObjectFactory

class InventoryKeywords {
    @Keyword
    def sortByVisibleText(String optionLabel) {
        WebUI.selectOptionByLabel(ObjectRepository.findTestObject('Inventory/select_sort'), optionLabel, false)
    }

    @Keyword
    List<BigDecimal> getDisplayedPrices() {
        List<WebElement> priceElements = WebUI.findWebElements(TestObjectFactory.byCss('.inventory_item_price'), 10)
        priceElements.collect { WebElement element ->
            new BigDecimal(element.getText().replace('$', '').trim())
        }
    }

    @Keyword
    def verifyPricesSortedAscending() {
        List<BigDecimal> actual = getDisplayedPrices()
        List<BigDecimal> expected = new ArrayList<>(actual)
        Collections.sort(expected)
        assert actual == expected : "Expected ascending prices ${expected} but found ${actual}"
    }

    @Keyword
    def verifyPricesSortedDescending() {
        List<BigDecimal> actual = getDisplayedPrices()
        List<BigDecimal> expected = new ArrayList<>(actual)
        Collections.sort(expected, Collections.reverseOrder())
        assert actual == expected : "Expected descending prices ${expected} but found ${actual}"
    }

    @Keyword
    def addProductToCart(String productName) {
        WebUI.click(TestObjectFactory.byXpath("//div[@class='inventory_item_name' and normalize-space(text())='${productName}']/ancestor::div[@class='inventory_item']//button"))
    }

    @Keyword
    def removeProductFromInventory(String productName) {
        WebUI.click(TestObjectFactory.byXpath("//div[@class='inventory_item_name' and normalize-space(text())='${productName}']/ancestor::div[@class='inventory_item']//button[contains(.,'Remove')]"))
    }

    @Keyword
    def openProductDetail(String productName) {
        WebUI.click(TestObjectFactory.byXpath("//div[@class='inventory_item_name' and normalize-space(text())='${productName}']"))
    }

    @Keyword
    def verifyProductDetailVisible(String productName) {
        WebUI.verifyTextPresent(productName, false)
        WebUI.verifyElementVisible(ObjectRepository.findTestObject('Inventory/btn_back_to_products'))
    }

    @Keyword
    def clickBackToProducts() {
        WebUI.click(ObjectRepository.findTestObject('Inventory/btn_back_to_products'))
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Inventory/lbl_products_title'), 10)
    }

    @Keyword
    def openCart() {
        WebUI.click(ObjectRepository.findTestObject('Inventory/icon_cart'))
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Cart/lbl_cart_title'), 10)
    }

    @Keyword
    def verifyCartBadgeCount(int expectedCount) {
        if (expectedCount == 0) {
            boolean present = WebUI.verifyElementPresent(ObjectRepository.findTestObject('Inventory/badge_cart'), 2, FailureHandling.OPTIONAL)
            assert !present : 'Expected no cart badge but badge is still visible'
            return
        }

        WebUI.verifyElementText(ObjectRepository.findTestObject('Inventory/badge_cart'), expectedCount.toString())
    }

    @Keyword
    def addProductsFromPipeSeparatedList(String productNames) {
        productNames.split(/\|/).collect { it.trim() }.findAll { !it.isEmpty() }.each { String productName ->
            addProductToCart(productName)
        }
    }
}
