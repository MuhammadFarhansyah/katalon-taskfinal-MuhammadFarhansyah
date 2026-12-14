import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType

Mobile.startExistingApplication('com.saucelabs.mydemoapp.android', FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/WebView/android.widget.ImageView'), 10)

Mobile.tap(findTestObject('Object Repository/WebView/android.widget.TextView - WebView (1)'), 10)

Mobile.setText(findTestObject('Object Repository/WebView/android.widget.EditText - httpswww.website.com'), 'www.google', 
    10)

Mobile.hideKeyboard(FailureHandling.OPTIONAL)

Mobile.tap(findTestObject('Object Repository/WebView/android.widget.Button - Go To Site (1)'), 10)

TestObject errorMsg = new TestObject('lbl_webview_https_error')

errorMsg.addProperty('xpath', ConditionType.EQUALS, '//*[contains(@text,\'Please provide a correct https url\') or contains(@content-desc,\'Please provide a correct https url\')]')

Mobile.waitForElementPresent(findTestObject('WebView/Error MSG WebView'), 10)

Mobile.verifyElementExist(findTestObject('WebView/Error MSG WebView'), 10)

Mobile.closeApplication()

