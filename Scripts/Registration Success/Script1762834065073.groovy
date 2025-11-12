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
import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.ConditionType

def testData = TestDataFactory.findTestData('Data Files/Student List')

for (int i = 1; i <= testData.getRowNumbers(); i++) {
	
	WebUI.openBrowser(GlobalVariable.baseUrl)
	
	String first = testData.getValue('First Name', i)
	String last = testData.getValue('Last Name', i)
	String name = first + " " + last
	String email = testData.getValue('Email', i)
	String gender = testData.getValue('Gender', i)
	String mobile = testData.getValue('Mobile', i)
	String dob = testData.getValue('DOB', i)
	String subjects = testData.getValue('Subjects', i)
	String hobbies = testData.getValue('Hobbies', i)
	String address = testData.getValue('Address', i)
	String state = testData.getValue('State', i)
	String city = testData.getValue('City', i)
	String stateCity = state + " " + city
	
	List<String> selectedHobbies = hobbies.split(',').collect { it.trim().toLowerCase() }
	List<String> subjectList = subjects.split(',').collect { it.trim() }
	
	SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)
	SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMMM,yyyy", Locale.ENGLISH)
	
	Date date = inputFormat.parse(dob)
	String formattedDob = outputFormat.format(date)
	
	
	WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_Name_firstName'), first)
	
	WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_Name_lastName'), last)
	
	WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_Email_userEmail'), email)
	
	switch (gender) {
		case 'Male':
			WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Male'))
		break
		case 'Female':
			WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Female'))
		break
		case 'Other':
			WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Other'))
		break
		default:
			WebUI.comment("Gender tidak dikenali: " + gender)
			break
	}
	
	WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/input_(10 Digits)_userNumber'), mobile)
	
	WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Date of Birth_dateOfBirthInput'), Keys.chord(Keys.CONTROL, 'a'))
	WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Date of Birth_dateOfBirthInput'), dob)
	WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Date of Birth_dateOfBirthInput'), Keys.chord(Keys.ESCAPE))
	
	WebUI.delay(1)
	
	WebUI.click(findTestObject('Object Repository/Page_DEMOQA/div_Subjects'))
	
	for (String subject : subjectList) {
		WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Subjects_subjectsInput'), subject)
		WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Subjects_subjectsInput'), Keys.chord(Keys.ENTER))
		WebUI.delay(0.5) // opsional, beri jeda antar input
	}
	
	WebUI.scrollToElement(findTestObject('Object Repository/Page_DEMOQA/button_Submit'), 3)
	WebUI.waitForElementVisible(findTestObject('Object Repository/Page_DEMOQA/button_Submit'), 3)
	
	for (String hobby : selectedHobbies) {
		switch (hobby) {
			case 'sports':
				WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Sports'))
				break
			case 'reading':
				WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Reading'))
				break
			case 'music':
				WebUI.click(findTestObject('Object Repository/Page_DEMOQA/label_Music'))
				break
			default:
				WebUI.comment("Hobi tidak dikenali: " + hobby)
				break
		}
	}

	
	WebUI.setText(findTestObject('Object Repository/Page_DEMOQA/textarea_Current Address_currentAddress'), address)
	
	WebUI.click(findTestObject('Object Repository/Page_DEMOQA/div_Select State'))
	String stateObjectName = 'div_' + state
	WebUI.click(findTestObject('Object Repository/Page_DEMOQA/State and City/' + stateObjectName))
	
	WebUI.delay(1)
	
	WebUI.click(findTestObject('Object Repository/Page_DEMOQA/div_Select City'))
	String cityObjectName = 'div_' + city
	WebUI.click(findTestObject('Object Repository/Page_DEMOQA/State and City/' + cityObjectName))
	
	WebUI.click(findTestObject('Object Repository/Page_DEMOQA/button_Submit'))
	
	WebUI.verifyElementPresent(findTestObject('Object Repository/Page_DEMOQA/div_Thanks for submitting the form'),5)

	String resName = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Student Name'))
	String resEmail = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Student Email'))
	String resGender = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Gender'))
	String resMobile = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Mobile'))
	String resDob = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_DOB'))
	String resSubjects = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Subjects'))
	String resHobbies = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Hobbies'))
	String resPicture = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Picture'))
	String resAddress = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_Address'))
	String resStateCity = WebUI.getText(findTestObject('Object Repository/Page_DEMOQA/td_State and City'))
	
	WebUI.verifyEqual(name, resName)
	WebUI.verifyEqual(email, resEmail)
	WebUI.verifyEqual(gender, resGender)
	WebUI.verifyEqual(mobile, resMobile)
	WebUI.verifyEqual(formattedDob, resDob)
	WebUI.verifyEqual(subjects, resSubjects)
	WebUI.verifyEqual(hobbies, resHobbies)
	WebUI.verifyEqual(address, resAddress)
	WebUI.verifyEqual(stateCity, resStateCity)
	
	
	WebUI.click(findTestObject('Object Repository/Page_DEMOQA/button_Close'))
	
	WebUI.closeBrowser()
}





