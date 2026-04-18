String normalize(String value) {
    value == '<blank>' ? '' : value
}

try {
    List<String> parts = payload.split(/\|\|/, 3) as List<String>
    String username = normalize(parts[0])
    String password = normalize(parts[1])
    String expectedError = parts[2]

    CustomKeywords.'pages.LoginKeywords.openLoginPage'()
    CustomKeywords.'pages.LoginKeywords.login'(username, password)
    CustomKeywords.'pages.LoginKeywords.assertLoginError'(expectedError)
} finally {
    CustomKeywords.'pages.LoginKeywords.closeBrowserIfOpen'()
}
