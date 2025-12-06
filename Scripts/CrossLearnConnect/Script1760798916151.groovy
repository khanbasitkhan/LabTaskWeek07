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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://crosslearnconnect.com/contact/')

WebUI.setText(findTestObject('Object Repository/CrossLearnConnect/Page_Contact - Cross Learn Connect/input_Get a Free Trial_your-name'), 
    'Danish Shabbir')

WebUI.setText(findTestObject('Object Repository/CrossLearnConnect/Page_Contact - Cross Learn Connect/input_Get a Free Trial_your-email'), 
    'danishshabbir110@gmail.com')

WebUI.selectOptionByValue(findTestObject('Object Repository/CrossLearnConnect/Page_Contact - Cross Learn Connect/select_Get a Free Trial_menu-58'), 
    'Python', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/CrossLearnConnect/Page_Contact - Cross Learn Connect/select_Get a Free Trial_menu-809'), 
    'Pakistan', true)

WebUI.click(findTestObject('Object Repository/CrossLearnConnect/Page_Contact - Cross Learn Connect/div_Get a Free Trial_selected-flag'))

WebUI.setText(findTestObject('Object Repository/CrossLearnConnect/Page_Contact - Cross Learn Connect/input_land Islands_intl_tel-523-cf7it-national'), 
    '03020058872')

WebUI.click(findTestObject('Object Repository/CrossLearnConnect/Page_Contact - Cross Learn Connect/input_land Islands_wpcf7-form-control wpcf7_4239d7'))

WebUI.closeBrowser()

