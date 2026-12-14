import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

def editFieldByIndex(int index) {
    TestObject field = new TestObject('edit_field_' + index)
    field.addProperty('xpath', ConditionType.EQUALS, "(//android.widget.EditText)[" + index + "]")
    return field
}

def assertLoginFailed() {
    Mobile.verifyElementExist(findTestObject('Object Repository/Login/android.widget.Button - Login'), 10)
}

Mobile.startExistingApplication('com.saucelabs.mydemoapp.android', FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/Login/android.widget.ImageView'), 10)
Mobile.tap(findTestObject('Object Repository/Login/android.widget.TextView - Log In'), 10)

if (username != null && username.trim() != '') {
    Mobile.setText(editFieldByIndex(1), username.trim(), 10)
}

if (password != null && password.trim() != '') {
    Mobile.setText(editFieldByIndex(2), password.trim(), 10)
}

Mobile.hideKeyboard(FailureHandling.OPTIONAL)
Mobile.tap(findTestObject('Object Repository/Login/android.widget.Button - Login'), 10)

switch (scenario) {
    case 'empty_all':
    case 'empty_pass':
    case 'locked_user':
        assertLoginFailed()
        break

    case 'valid_login':
        TestObject productsTitle = new TestObject('lbl_products')
        productsTitle.addProperty('xpath', ConditionType.EQUALS, "//*[contains(@text,'Products')]")
        Mobile.verifyElementExist(productsTitle, 10)
        break

    default:
        assertLoginFailed()
        break
}

Mobile.closeApplication()