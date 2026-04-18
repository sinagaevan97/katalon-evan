package pages

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class CheckoutKeywords {
    @Keyword
    def fillCustomerInformation(String firstName, String lastName, String postalCode) {
        WebUI.setText(ObjectRepository.findTestObject('Checkout/input_first_name'), firstName)
        WebUI.setText(ObjectRepository.findTestObject('Checkout/input_last_name'), lastName)
        WebUI.setText(ObjectRepository.findTestObject('Checkout/input_postal_code'), postalCode)
    }

    @Keyword
    def continueCheckout() {
        WebUI.click(ObjectRepository.findTestObject('Checkout/btn_continue'))
    }

    @Keyword
    def verifyCheckoutError(String expectedMessage) {
        WebUI.verifyElementText(ObjectRepository.findTestObject('Checkout/txt_error'), "Error: ${expectedMessage}")
    }

    @Keyword
    def verifyOverviewLoaded() {
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Checkout/lbl_overview_title'), 10)
        WebUI.verifyElementText(ObjectRepository.findTestObject('Checkout/lbl_overview_title'), 'Checkout: Overview')
    }

    @Keyword
    def finishCheckout() {
        WebUI.click(ObjectRepository.findTestObject('Checkout/btn_finish'))
    }

    @Keyword
    def verifyCheckoutComplete() {
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Checkout/lbl_complete_header'), 10)
        WebUI.verifyElementText(ObjectRepository.findTestObject('Checkout/lbl_complete_header'), 'Thank you for your order!')
    }

    @Keyword
    def cancelCheckoutInformation() {
        WebUI.click(ObjectRepository.findTestObject('Checkout/btn_cancel'))
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Cart/lbl_cart_title'), 10)
    }
}
