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
// 1. MULAI DARI KATALOG: Buka halaman katalog utama produk
WebUI.openBrowser('https://sauce-demo.myshopify.com')
WebUI.maximizeWindow()

// 2. FUNGSIONAL BARU: Klik gambar jaket abu-abu untuk masuk ke detail produk
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Catalog/img_GreyJacket'), 10)
WebUI.click(findTestObject('Object Repository/Page_Catalog/img_GreyJacket'))
WebUI.waitForPageLoad(10)

// 3. Klik tombol 'Add to Cart' di halaman detail produk
WebUI.click(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'))
WebUI.delay(2)

// 4. TRIK KAMU: Pindah kembali ke halaman katalog untuk memicu minicart/laci hitam
WebUI.navigateToUrl('https://sauce-demo.myshopify.com/collections/all')
WebUI.waitForPageLoad(10)

// 5. Buka laci keranjang
WebUI.waitForElementClickable(findTestObject('Object Repository/Component_Cart/lnk_Cart'), 10)
WebUI.click(findTestObject('Object Repository/Component_Cart/lnk_Cart'))

// 6. Klik tombol "CHECK OUT" di dalam laci
WebUI.waitForElementClickable(findTestObject('Object Repository/Component_Cart/btn_CheckoutDrawer'), 10)
WebUI.click(findTestObject('Object Repository/Component_Cart/btn_CheckoutDrawer'))
WebUI.waitForPageLoad(10)

// 7. ASERSI: Verifikasi perpindahan halaman sukses
WebUI.verifyMatch(WebUI.getUrl(), 'https://sauce-demo.myshopify.com/cart', false)

// 8. Klik Checkout
WebUI.click(findTestObject('Object Repository/Component_Cart/btn_Checkout_MainCart'))

// 8. ASERSI: Verifikasi perpindahan halaman sukses
assert WebUI.getUrl().contains('checkouts')

//// 10. Tutup browser
//WebUI.closeBrowser()