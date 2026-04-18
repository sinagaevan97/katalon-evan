try {
    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.loginAsStandardUser'()
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
