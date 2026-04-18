package utils

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject

class TestObjectFactory {
    static TestObject byCss(String cssSelector) {
        TestObject testObject = new TestObject("css_${cssSelector.hashCode()}")
        testObject.addProperty('css', ConditionType.EQUALS, cssSelector)
        testObject
    }

    static TestObject byXpath(String xpath) {
        TestObject testObject = new TestObject("xpath_${xpath.hashCode()}")
        testObject.addProperty('xpath', ConditionType.EQUALS, xpath)
        testObject
    }
}
