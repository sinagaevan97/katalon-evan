package pages

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import config.TestConfig

class LoginKeywords {
    private static final String LOGIN_ERROR_PREFIX = 'Epic sadface:'

    @Keyword
    def openLoginPage() {
        WebUI.openBrowser('')
        WebUI.maximizeWindow()
        WebUI.navigateToUrl(TestConfig.BASE_URL)
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('input_username'), 10)
    }

    @Keyword
    def login(String username, String password) {
        WebUI.setText(ObjectRepository.findTestObject('input_username'), username)
        WebUI.setText(ObjectRepository.findTestObject('input_password'), password)
        WebUI.click(ObjectRepository.findTestObject('btn_login'))
    }

    @Keyword
    def loginAsStandardUser() {
        login(TestConfig.STANDARD_USER, TestConfig.PASSWORD)
        assertInventoryLoaded()
    }

    @Keyword
    def assertInventoryLoaded() {
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Inventory/lbl_products_title'), 10)
        WebUI.verifyElementText(ObjectRepository.findTestObject('Inventory/lbl_products_title'), 'Products')
    }

    @Keyword
    def assertLoginError(String expectedMessage) {
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('Login/txt_error'), 10)
        WebUI.verifyElementText(ObjectRepository.findTestObject('Login/txt_error'), "${LOGIN_ERROR_PREFIX} ${expectedMessage}")
    }

    @Keyword
    def logout() {
        WebUI.click(ObjectRepository.findTestObject('Inventory/btn_menu'))
        WebUI.waitForElementClickable(ObjectRepository.findTestObject('Inventory/link_logout'), 10)
        WebUI.click(ObjectRepository.findTestObject('Inventory/link_logout'))
        WebUI.waitForElementVisible(ObjectRepository.findTestObject('input_username'), 10)
    }

    @Keyword
    def closeBrowserIfOpen() {
        WebUI.closeBrowser(FailureHandling.OPTIONAL)
    }
}
