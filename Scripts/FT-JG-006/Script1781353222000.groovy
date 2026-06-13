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

WebUI.navigateToUrl('http://localhost/kubooking/public/')

WebUI.click(findTestObject('TC_KuBooking/Page_Kubooking  Peminjaman Ruangan/a_Login (10)'))

WebUI.setText(findTestObject('TC_KuBooking/Page_Login - Kubooking/input_Masukan NIM_NIP (10)'), '2407411044')

WebUI.click(findTestObject('TC_KuBooking/Page_Login - Kubooking/input_Password (10)'))

WebUI.setEncryptedText(findTestObject('TC_KuBooking/Page_Login - Kubooking/input_Password (10)'), 'tzH6RvlfSTg=')

WebUI.click(findTestObject('TC_KuBooking/Page_Login - Kubooking/button_Login (10)'))

WebUI.click(findTestObject('TC_KuBooking/Page_Kubooking Dashboard/button_btnGabung (3)'))

WebUI.setText(findTestObject('TC_KuBooking/Page_Kubooking Dashboard/input_Masukkan kode (3)'), 'JOIN01')

WebUI.click(findTestObject('TC_KuBooking/Page_Kubooking Dashboard/button_btnGabungOk (3)'))

WebUI.click(findTestObject('TC_KuBooking/Page_Kubooking - Booking Ruangan/a_Beranda'))

WebUI.click(findTestObject('TC_KuBooking/Page_Kubooking Dashboard/button_btnGabung (3)'))

WebUI.setText(findTestObject('TC_KuBooking/Page_Kubooking Dashboard/input_Masukkan kode (3)'), 'JOIN01')

WebUI.click(findTestObject('TC_KuBooking/Page_Kubooking Dashboard/button_btnGabungOk (3)'))

