try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
    CustomKeywords.'pages.LoginKeywords.logout'()
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
