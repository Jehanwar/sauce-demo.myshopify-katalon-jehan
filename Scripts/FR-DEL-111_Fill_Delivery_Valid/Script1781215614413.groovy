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
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling

// 1. PANGGIL PROSES AWAL (Buka browser, login, tambah 1 barang sampai ke halaman /cart)
WebUI.callTestCase(findTestCase('Test Cases/FR-C-01_Add Product to Cart'), [:], FailureHandling.STOP_ON_FAILURE)

// 2. Pastikan form checkout sudah termuat sempurna
WebUI.waitForElementPresent(findTestObject('Object Repository/Component_Checkout/input_Email'), 15)
// ==========================================
// FR-DEL-10: Checkbox Email Marketing
// ==========================================
// Di Shopify, biasanya default-nya sudah checked (tercentang).
// Sesuai spek kamu, aksinya adalah melakukan UNCHECK:
WebUI.uncheck(findTestObject('Object Repository/Component_Checkout/chk_EmailMarketing'))

// Verifikasi untuk memastikan kalau dia beneran sudah UNCHECKED
WebUI.verifyElementNotChecked(findTestObject('Object Repository/Component_Checkout/chk_EmailMarketing'), 5)

// 2. Jalankan FR-DEL-01: Isi seksi Contact & Delivery dengan data valid sesuai spek
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_Email'), 'test@email.com')
WebUI.selectOptionByLabel(findTestObject('Object Repository/Component_Checkout/select_Country'), 'Indonesia', false)
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_FirstName'), 'Jehan')
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_LastName'), 'Santoso')
WebUI.setText(findTestObject( 'Object Repository/Component_Checkout/input_Company'), 'Mitech')
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_Address'), 'Jl. Merdeka No. 1')
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_Apartment'), 'Pop Apart')
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_City'), 'Bali')

// Pilih provinsi secara dinamis
WebUI.selectOptionByLabel(findTestObject('Object Repository/Component_Checkout/select_Province'), 'Bali', false)
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_PostalCode'), '10110')
WebUI.setText(findTestObject('Object Repository/Component_Checkout/input_Phone'), '0852-1234-1234')
// ==========================================
// FR-DEL-11: Checkbox Save Information
// ==========================================
// Di Shopify, default-nya kosong (unchecked).
// Sesuai spek kamu, aksinya adalah melakukan CHECK (mencentang):
WebUI.check(findTestObject('Object Repository/Component_Checkout/chk_SaveInformation'))

// Verifikasi untuk memastikan kalau dia beneran sudah CHECKED
WebUI.verifyElementChecked(findTestObject('Object Repository/Component_Checkout/chk_SaveInformation'), 5)



