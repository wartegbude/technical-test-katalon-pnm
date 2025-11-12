import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import java.text.SimpleDateFormat
import java.util.Calendar
import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.ConditionType

def testData = TestDataFactory.findTestData('Data Files/Student List')

// Ambil tanggal sekarang
Calendar cal = Calendar.getInstance()
cal.add(Calendar.DAY_OF_MONTH, -10)
SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)
String formattedDate = sdf.format(cal.getTime())

String projectDir = System.getProperty("user.dir")
String filePath = projectDir + "\\DataFiles\\alfamart-promo.jpg"


WebUI.openBrowser(GlobalVariable.baseUrl)
	
	
WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_Name_firstName'), "First")
	
WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_Name_lastName'), "Last")
	
WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_Email_userEmail'), "testmail123@mail.com")
	
WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Male'))
	
WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_(10 Digits)_userNumber'), "1299930231")
	
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Date of Birth_dateOfBirthInput'), Keys.chord(Keys.CONTROL, 'a'))
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Date of Birth_dateOfBirthInput'), formattedDate)
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Date of Birth_dateOfBirthInput'), Keys.chord(Keys.ESCAPE))
WebUI.delay(2)
	
WebUI.click(findTestObject('Object Repository/Page_DEMOQA/div_Subjects'))
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Subjects_subjectsInput'), "Math")
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Subjects_subjectsInput'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Sports'))

WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Reading'))

WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Music'))

WebUI.scrollToElement(findTestObject('Object Repository/Page_DEMOQA/button_Submit'), 3)
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_DEMOQA/button_Submit'), 3)

WebUI.uploadFile(findTestObject('Object Repository/Page_DEMOQA/input_Select picture_uploadPicture'), filePath)

WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/textarea_Current Address_currentAddress'), "Testing Address field with katalon")

WebUI.click(findTestObject('Object Repository/Page_DEMOQA/div_Select State'))
WebUI.click(findTestObject('Object Repository/Page_DEMOQA/State and City/div_NCR'))

WebUI.delay(1)

WebUI.click(findTestObject('Object Repository/Page_DEMOQA/div_Select City'))
WebUI.click(findTestObject('Object Repository/Page_DEMOQA/State and City/div_Delhi'))

WebUI.click(findTestObject('Object Repository/Page_DEMOQA/button_Submit'))

WebUI.verifyElementNotPresent(findTestObject('Object Repository/Page_DEMOQA/div_Thanks for submitting the form'),5)

WebUI.closeBrowser()



