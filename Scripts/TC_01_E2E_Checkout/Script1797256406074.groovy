import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

def swipeDownOnce() {
    int w = Mobile.getDeviceWidth()
    int h = Mobile.getDeviceHeight()
    Mobile.swipe((int)(w * 0.5), (int)(h * 0.78), (int)(w * 0.5), (int)(h * 0.28))
}

def tapByLabelOrFallback(String label, def fallbackObject) {
    TestObject dynamicBtn = new TestObject('btn_' + label.replaceAll('\\s+', '_'))
    dynamicBtn.addProperty('xpath', ConditionType.EQUALS, "//*[contains(@text,'" + label + "') or contains(@content-desc,'" + label + "')]")

    if (Mobile.waitForElementPresent(dynamicBtn, 5, FailureHandling.OPTIONAL)) {
        Mobile.tap(dynamicBtn, 10)
    } else if (Mobile.waitForElementPresent(fallbackObject, 3, FailureHandling.OPTIONAL)) {
        Mobile.tap(fallbackObject, 10)
    } else {
        int w = Mobile.getDeviceWidth()
        int h = Mobile.getDeviceHeight()
        Mobile.tapAtPosition((int)(w * 0.5), (int)(h * 0.88))
    }
}

Mobile.startExistingApplication('com.saucelabs.mydemoapp.android', FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/Place Order/android.widget.ImageView (4)'), 10)

// Swipe ke bawah agar tombol Add to cart kelihatan
swipeDownOnce()
tapByLabelOrFallback('Add to cart', findTestObject('Object Repository/Place Order/android.widget.Button - Add to cart'))

Mobile.tap(findTestObject('Object Repository/Place Order/android.widget.ImageView (5)'), 10)

Mobile.tap(findTestObject('Object Repository/Place Order/android.widget.Button - Proceed To Checkout'), 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText'), 'bod@example.com', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText (1)'), '10203040', 10)

Mobile.hideKeyboard(FailureHandling.OPTIONAL)

Mobile.tap(findTestObject('Object Repository/Place Order/android.widget.Button - Login'), 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - Rebecca Winter'), 'QA Testing', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - Mandorley 112 (1)'), 'Indonesia', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - Entrance 1'), 'Indonesia', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - Truro'), 'Tangerang', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - 89750'), '12345', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - United Kingdom'), 'Indonesia', 10)

Mobile.hideKeyboard(FailureHandling.OPTIONAL)

// Tombol To Payment sudah kelihatan langsung tanpa swipe
Mobile.tap(findTestObject('Object Repository/Place Order/android.widget.Button - To Payment'), 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - Rebecca Winter (1)'), 'Farhan', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - 3258 1256 7568 7891'), '3258125675687891', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - 0325 (1)'), '03/25', 10)

Mobile.setText(findTestObject('Object Repository/Place Order/android.widget.EditText - 123'), '123', 10)

Mobile.hideKeyboard(FailureHandling.OPTIONAL)
Mobile.delay(1)

// Swipe di bagian bawah untuk Review Order & Place Order
swipeDownOnce()
tapByLabelOrFallback('Review Order', findTestObject('Object Repository/Place Order/android.widget.Button - Review Order'))
Mobile.delay(1)

swipeDownOnce()
tapByLabelOrFallback('Place Order', findTestObject('Object Repository/Place Order/android.widget.Button - Place Order'))
Mobile.delay(1)

tapByLabelOrFallback('Continue Shopping', findTestObject('Object Repository/Place Order/android.widget.Button - Continue Shopping'))

Mobile.closeApplication()