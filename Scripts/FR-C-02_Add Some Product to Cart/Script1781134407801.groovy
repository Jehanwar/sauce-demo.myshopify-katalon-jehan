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

// --- PRODUK 1: GREY JACKET ---
// 1. Buka halaman utama toko
WebUI.openBrowser('https://sauce-demo.myshopify.com/')
WebUI.maximizeWindow()

// 2. Pilih Produk 1 dari Katalog dan Tambahkan ke Cart
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Catalog/img_GreyJacket'), 10)
WebUI.click(findTestObject('Object Repository/Page_Catalog/img_GreyJacket'))
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'), 10)
WebUI.click(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'))
WebUI.delay(1.5) // Jeda sinkronisasi session cart

// --- PRODUK 2: NOIR JACKET ---
// 3. Kembali ke halaman utama untuk mengambil produk kedua
WebUI.navigateToUrl('https://sauce-demo.myshopify.com/')
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Catalog/img_NoirJacket'), 10)
WebUI.click(findTestObject('Object Repository/Page_Catalog/img_NoirJacket'))
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'), 10)
WebUI.click(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'))
WebUI.delay(1.5)

// --- PRODUK 3: STRIPED TOP ---
// 4. Kembali ke halaman utama untuk mengambil produk ketiga
WebUI.navigateToUrl('https://sauce-demo.myshopify.com/')
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Catalog/img_StripedTop'), 10)
WebUI.click(findTestObject('Object Repository/Page_Catalog/img_StripedTop'))
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'), 10)
WebUI.click(findTestObject('Object Repository/Page_Product_Detail/btn_AddToCart'))
WebUI.delay(1.5)

// --- VERIFIKASI KE HALAMAN CART ---
// 5. Trik Jitu: Pindah ke halaman katalog utama untuk memicu render laci keranjang
WebUI.navigateToUrl('https://sauce-demo.myshopify.com/collections/all')

// 6. Buka laci keranjang via Component_Cart
WebUI.waitForElementClickable(findTestObject('Object Repository/Component_Cart/lnk_Cart'), 10)
WebUI.click(findTestObject('Object Repository/Component_Cart/lnk_Cart'))

// 7. Klik tombol CHECK OUT di dalam laci untuk pindah ke halaman /cart
WebUI.waitForElementClickable(findTestObject('Object Repository/Component_Cart/btn_CheckoutDrawer'), 10)
WebUI.click(findTestObject('Object Repository/Component_Cart/btn_CheckoutDrawer'))
WebUI.waitForPageLoad(10)

// 8. ASERSI: Pastikan halaman berhasil berpindah ke /cart dengan selamat
WebUI.verifyMatch(WebUI.getUrl(), 'https://sauce-demo.myshopify.com/cart', false)

// 9. Tutup browser, eksekusi selesai
WebUI.closeBrowser()